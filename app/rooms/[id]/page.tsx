"use client";

import type React from "react";

import { Button } from "@/components/ui/button";
import {
  Card,
  CardContent,
  CardDescription,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import { Badge } from "@/components/ui/badge";
import { Label } from "@/components/ui/label";
import { Input } from "@/components/ui/input";
import { Textarea } from "@/components/ui/textarea";
import {
  Building2,
  Users,
  MapPin,
  Calendar,
  Clock,
  ArrowLeft,
} from "lucide-react";
import Link from "next/link";
import { useEffect, useState } from "react";
import { useParams, useRouter } from "next/navigation";
import { apiClient, type ConferenceRoom } from "@/lib/api";
import Image from "next/image";
import { useToast } from "@/hooks/use-toast";

export default function RoomDetailPage() {
  const params = useParams();
  const router = useRouter();
  const { toast } = useToast();
  const [room, setRoom] = useState<ConferenceRoom | null>(null);
  const [loading, setLoading] = useState(true);
  const [user, setUser] = useState<any>(null);
  const [bookingLoading, setBookingLoading] = useState(false);

  // Form state
  const [date, setDate] = useState("");
  const [startTime, setStartTime] = useState("");
  const [endTime, setEndTime] = useState("");
  const [attendees, setAttendees] = useState("");
  const [purpose, setPurpose] = useState("");
  const [notes, setNotes] = useState("");

  useEffect(() => {
    // Check if user is logged in
    const storedUser = localStorage.getItem("user");
    if (storedUser) {
      setUser(JSON.parse(storedUser));
    }

    // Fetch room details
    if (params.id) {
      apiClient
        .getRoomById(params.id as string)
        .then(setRoom)
        .finally(() => setLoading(false));
    }
  }, [params.id]);

  const downloadJSON = (data: any, filename: string) => {
    const jsonBlob = new Blob([JSON.stringify(data, null, 2)], {
      type: "application/json",
    });
    const url = URL.createObjectURL(jsonBlob);
    const link = document.createElement("a");
    link.href = url;
    link.download = filename;
    link.click();
    URL.revokeObjectURL(url);
  };

  const downloadCSV = (data: any, filename: string) => {
    const csvContent = [
      [
        "Booking ID",
        "User",
        "Room",
        "Location",
        "Date",
        "Start Time",
        "End Time",
        "Attendees",
        "Purpose",
        "Notes",
        "Booked At",
      ],
      [
        data.bookingId,
        data.userName,
        data.roomName,
        data.location,
        data.date,
        data.startTime,
        data.endTime,
        data.attendees,
        data.purpose,
        data.notes || "N/A",
        data.bookedAt,
      ],
    ]
      .map((row) => row.map((cell) => `"${cell}"`).join(","))
      .join("\n");

    const csvBlob = new Blob([csvContent], {
      type: "text/csv;charset=utf-8;",
    });
    const url = URL.createObjectURL(csvBlob);
    const link = document.createElement("a");
    link.href = url;
    link.download = filename;
    link.click();
    URL.revokeObjectURL(url);
  };

  const handleBooking = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!user) {
      toast({
        title: "Authentication Required",
        description: "Please sign in to book a room",
        variant: "destructive",
      });
      router.push("/login");
      return;
    }

    if (!room) return;

    setBookingLoading(true);

    try {
      // Combine date and time for API
      const startDateTime = `${date}T${startTime}:00`;
      const endDateTime = `${date}T${endTime}:00`;

      await apiClient.createBooking({
        userId: user.userId,
        roomId: room.roomId,
        startTime: startDateTime,
        endTime: endDateTime,
        purpose,
        attendees: Number.parseInt(attendees),
        notes,
      });

      // Создание данных бронирования
      const bookingData = {
        bookingId: `BK-${Date.now()}`,
        userId: user.userId,
        userName: `${user.firstName} ${user.lastName}`,
        roomId: room.roomId,
        roomName: room.name,
        location: room.location,
        date: date,
        startTime: startTime,
        endTime: endTime,
        attendees: attendees,
        purpose: purpose,
        notes: notes,
        bookedAt: new Date().toISOString(),
      };

      // Скачивание файлов
      downloadJSON(bookingData, `booking-${bookingData.bookingId}.json`);
      downloadCSV(bookingData, `booking-${bookingData.bookingId}.csv`);

      toast({
        title: "Бронирование подтверждено!",
        description: `${room.name} забронирован на ${date}. Файлы сохранены.`,
      });

      // Reset form
      setDate("");
      setStartTime("");
      setEndTime("");
      setAttendees("");
      setPurpose("");
      setNotes("");

      // Redirect to bookings page after 2 seconds
      setTimeout(() => {
        router.push("/my-bookings");
      }, 2000);
    } catch (error) {
      toast({
        title: "Ошибка бронирования",
        description:
          "Произошла ошибка при создании бронирования. Попробуйте снова.",
        variant: "destructive",
      });
    } finally {
      setBookingLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <p className="text-muted-foreground">Loading room details...</p>
      </div>
    );
  }

  if (!room) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <p className="text-muted-foreground">Room not found</p>
      </div>
    );
  }

  return (
    <div className="flex flex-col min-h-screen">
      {/* Header */}
      <header className="sticky top-0 z-50 w-full border-b bg-background/95 backdrop-blur supports-[backdrop-filter]:bg-background/60">
        <div className="container flex h-16 items-center justify-between">
          <Link href="/" className="flex items-center gap-2">
            <Building2 className="h-6 w-6 text-primary" />
            <span className="text-xl font-semibold">ConferenceBook</span>
          </Link>
          <nav className="hidden md:flex items-center gap-6">
            <Link
              href="/rooms"
              className="text-sm font-medium hover:text-primary transition-colors"
            >
              Browse Rooms
            </Link>
            <Link
              href="/my-bookings"
              className="text-sm font-medium hover:text-primary transition-colors"
            >
              My Bookings
            </Link>
          </nav>
          <div className="flex items-center gap-4">
            {user ? (
              <span className="text-sm text-muted-foreground hidden md:inline">
                {user.firstName} {user.lastName}
              </span>
            ) : (
              <Link href="/login">
                <Button variant="ghost">Sign In</Button>
              </Link>
            )}
          </div>
        </div>
      </header>

      {/* Page Content */}
      <main className="flex-1 py-12">
        <div className="container">
          <Link
            href="/rooms"
            className="inline-flex items-center text-sm text-muted-foreground hover:text-primary mb-6"
          >
            <ArrowLeft className="h-4 w-4 mr-2" />
            Back to all rooms
          </Link>

          <div className="grid lg:grid-cols-3 gap-8">
            {/* Room Details */}
            <div className="lg:col-span-2 space-y-6">
              {/* Main Image */}
              <div className="aspect-video rounded-lg overflow-hidden border relative">
                <Image
                  src={room.imageUrl || "/placeholder.svg"}
                  alt={room.name}
                  fill
                  className="object-cover"
                />
              </div>

              {/* Room Info */}
              <Card>
                <CardHeader>
                  <div className="flex items-start justify-between">
                    <div>
                      <CardTitle className="text-2xl mb-2">
                        {room.name}
                      </CardTitle>
                      <CardDescription className="flex flex-col gap-2">
                        <span className="flex items-center gap-2">
                          <MapPin className="h-4 w-4" />
                          {room.location}
                        </span>
                        <span className="flex items-center gap-2">
                          <Users className="h-4 w-4" />
                          Capacity: {room.capacity} people
                        </span>
                      </CardDescription>
                    </div>
                    {room.available && (
                      <Badge className="bg-green-500">Available</Badge>
                    )}
                  </div>
                </CardHeader>
                <CardContent className="space-y-6">
                  <div>
                    <h3 className="font-semibold mb-2">Description</h3>
                    <p className="text-muted-foreground">{room.description}</p>
                  </div>

                  <div>
                    <h3 className="font-semibold mb-3">
                      Equipment & Amenities
                    </h3>
                    <div className="grid grid-cols-2 gap-2">
                      {room.equipment.map((item) => (
                        <Badge
                          key={item}
                          variant="secondary"
                          className="justify-start"
                        >
                          {item}
                        </Badge>
                      ))}
                    </div>
                  </div>
                </CardContent>
              </Card>
            </div>

            {/* Booking Form */}
            <div className="lg:col-span-1">
              <Card className="sticky top-24">
                <CardHeader>
                  <CardTitle>Book This Room</CardTitle>
                  <CardDescription>
                    Fill in the details to reserve this space
                  </CardDescription>
                </CardHeader>
                <CardContent>
                  <form onSubmit={handleBooking} className="space-y-4">
                    <div className="space-y-2">
                      <Label htmlFor="date">Date</Label>
                      <div className="relative">
                        <Calendar className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
                        <Input
                          id="date"
                          type="date"
                          className="pl-10"
                          value={date}
                          onChange={(e) => setDate(e.target.value)}
                          min={new Date().toISOString().split("T")[0]}
                          required
                        />
                      </div>
                    </div>

                    <div className="grid grid-cols-2 gap-4">
                      <div className="space-y-2">
                        <Label htmlFor="start-time">Start Time</Label>
                        <div className="relative">
                          <Clock className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
                          <Input
                            id="start-time"
                            type="time"
                            className="pl-10"
                            value={startTime}
                            onChange={(e) => setStartTime(e.target.value)}
                            required
                          />
                        </div>
                      </div>
                      <div className="space-y-2">
                        <Label htmlFor="end-time">End Time</Label>
                        <div className="relative">
                          <Clock className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
                          <Input
                            id="end-time"
                            type="time"
                            className="pl-10"
                            value={endTime}
                            onChange={(e) => setEndTime(e.target.value)}
                            required
                          />
                        </div>
                      </div>
                    </div>

                    <div className="space-y-2">
                      <Label htmlFor="attendees">Number of Attendees</Label>
                      <div className="relative">
                        <Users className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
                        <Input
                          id="attendees"
                          type="number"
                          placeholder="0"
                          min="1"
                          max={room.capacity}
                          className="pl-10"
                          value={attendees}
                          onChange={(e) => setAttendees(e.target.value)}
                          required
                        />
                      </div>
                      <p className="text-xs text-muted-foreground">
                        Max capacity: {room.capacity} people
                      </p>
                    </div>

                    <div className="space-y-2">
                      <Label htmlFor="purpose">Meeting Purpose</Label>
                      <Input
                        id="purpose"
                        placeholder="e.g., Team Planning Meeting"
                        value={purpose}
                        onChange={(e) => setPurpose(e.target.value)}
                        required
                      />
                    </div>

                    <div className="space-y-2">
                      <Label htmlFor="notes">Additional Notes (Optional)</Label>
                      <Textarea
                        id="notes"
                        placeholder="Any special requirements or setup needs..."
                        rows={3}
                        value={notes}
                        onChange={(e) => setNotes(e.target.value)}
                      />
                    </div>

                    <Button
                      type="submit"
                      className="w-full"
                      size="lg"
                      disabled={bookingLoading}
                    >
                      {bookingLoading ? "Booking..." : "Confirm Booking"}
                    </Button>

                    <p className="text-xs text-center text-muted-foreground">
                      You'll receive a confirmation notification after booking
                    </p>
                  </form>
                </CardContent>
              </Card>
            </div>
          </div>
        </div>
      </main>

      {/* Footer */}
      <footer className="border-t py-8 bg-muted/30 mt-12">
        <div className="container text-center text-sm text-muted-foreground">
          <p>&copy; 2025 ConferenceBook. All rights reserved.</p>
        </div>
      </footer>
    </div>
  );
}
