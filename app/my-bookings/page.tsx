"use client"

import { Button } from "@/components/ui/button"
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card"
import { Badge } from "@/components/ui/badge"
import { Building2, Calendar, Clock, MapPin, Users } from "lucide-react"
import Link from "next/link"
import { useEffect, useState } from "react"
import { useRouter } from "next/navigation"
import { apiClient, type Booking } from "@/lib/api"
import { useToast } from "@/hooks/use-toast"

export default function MyBookingsPage() {
  const router = useRouter()
  const { toast } = useToast()
  const [bookings, setBookings] = useState<Booking[]>([])
  const [loading, setLoading] = useState(true)
  const [user, setUser] = useState<any>(null)

  useEffect(() => {
    const storedUser = localStorage.getItem("user")
    if (!storedUser) {
      router.push("/login")
      return
    }

    const userData = JSON.parse(storedUser)
    setUser(userData)

    // Fetch user bookings
    apiClient
      .getUserBookings(userData.userId)
      .then(setBookings)
      .finally(() => setLoading(false))
  }, [router])

  const handleCancelBooking = async (bookingId: string) => {
    try {
      await apiClient.cancelBooking(bookingId)
      setBookings(bookings.filter((b) => b.bookingId !== bookingId))
      toast({
        title: "Booking Cancelled",
        description: "Your booking has been successfully cancelled",
      })
    } catch (error) {
      toast({
        title: "Error",
        description: "Failed to cancel booking. Please try again.",
        variant: "destructive",
      })
    }
  }

  const formatDate = (dateString: string) => {
    const date = new Date(dateString)
    return date.toLocaleDateString("en-US", { weekday: "long", year: "numeric", month: "long", day: "numeric" })
  }

  const formatTime = (dateString: string) => {
    const date = new Date(dateString)
    return date.toLocaleTimeString("en-US", { hour: "2-digit", minute: "2-digit" })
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
            <Link href="/rooms" className="text-sm font-medium hover:text-primary transition-colors">
              Browse Rooms
            </Link>
            <Link href="/my-bookings" className="text-sm font-medium text-primary">
              My Bookings
            </Link>
          </nav>
          <div className="flex items-center gap-4">
            {user && (
              <span className="text-sm text-muted-foreground hidden md:inline">
                {user.firstName} {user.lastName}
              </span>
            )}
          </div>
        </div>
      </header>

      {/* Page Content */}
      <main className="flex-1 py-12">
        <div className="container max-w-4xl">
          <div className="mb-8">
            <h1 className="text-4xl font-bold mb-2">My Bookings</h1>
            <p className="text-muted-foreground">View and manage your conference room reservations</p>
          </div>

          {loading ? (
            <div className="text-center py-12">
              <p className="text-muted-foreground">Loading bookings...</p>
            </div>
          ) : bookings.length === 0 ? (
            <Card>
              <CardContent className="py-12 text-center">
                <Calendar className="h-12 w-12 mx-auto mb-4 text-muted-foreground" />
                <h3 className="text-lg font-semibold mb-2">No Bookings Yet</h3>
                <p className="text-muted-foreground mb-6">You haven't made any room reservations</p>
                <Link href="/rooms">
                  <Button>Browse Available Rooms</Button>
                </Link>
              </CardContent>
            </Card>
          ) : (
            <div className="space-y-4">
              {bookings.map((booking) => (
                <Card key={booking.bookingId}>
                  <CardHeader>
                    <div className="flex items-start justify-between">
                      <div>
                        <CardTitle className="text-xl mb-1">{booking.purpose}</CardTitle>
                        <CardDescription>Booking ID: {booking.bookingId}</CardDescription>
                      </div>
                      <Badge
                        variant={
                          booking.status === "CONFIRMED"
                            ? "default"
                            : booking.status === "CANCELLED"
                              ? "destructive"
                              : "secondary"
                        }
                      >
                        {booking.status}
                      </Badge>
                    </div>
                  </CardHeader>
                  <CardContent className="space-y-4">
                    <div className="grid md:grid-cols-2 gap-4">
                      <div className="flex items-center gap-2 text-sm">
                        <Calendar className="h-4 w-4 text-muted-foreground" />
                        <span>{formatDate(booking.startTime)}</span>
                      </div>
                      <div className="flex items-center gap-2 text-sm">
                        <Clock className="h-4 w-4 text-muted-foreground" />
                        <span>
                          {formatTime(booking.startTime)} - {formatTime(booking.endTime)}
                        </span>
                      </div>
                      <div className="flex items-center gap-2 text-sm">
                        <Users className="h-4 w-4 text-muted-foreground" />
                        <span>{booking.attendees} attendees</span>
                      </div>
                      <div className="flex items-center gap-2 text-sm">
                        <MapPin className="h-4 w-4 text-muted-foreground" />
                        <span>Room ID: {booking.roomId}</span>
                      </div>
                    </div>
                    {booking.notes && (
                      <div className="text-sm">
                        <span className="font-medium">Notes:</span> {booking.notes}
                      </div>
                    )}
                    {booking.status !== "CANCELLED" && (
                      <div className="flex gap-2 pt-2">
                        <Button variant="destructive" size="sm" onClick={() => handleCancelBooking(booking.bookingId)}>
                          Cancel Booking
                        </Button>
                      </div>
                    )}
                  </CardContent>
                </Card>
              ))}
            </div>
          )}
        </div>
      </main>

      {/* Footer */}
      <footer className="border-t py-8 bg-muted/30">
        <div className="container text-center text-sm text-muted-foreground">
          <p>&copy; 2025 ConferenceBook. All rights reserved.</p>
        </div>
      </footer>
    </div>
  )
}
