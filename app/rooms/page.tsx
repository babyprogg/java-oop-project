"use client"

import { Button } from "@/components/ui/button"
import { Card, CardContent, CardDescription, CardFooter, CardHeader, CardTitle } from "@/components/ui/card"
import { Badge } from "@/components/ui/badge"
import { Input } from "@/components/ui/input"
import { Building2, Users, MapPin, Search } from "lucide-react"
import Link from "next/link"
import { useEffect, useState } from "react"
import { apiClient, type ConferenceRoom } from "@/lib/api"
import Image from "next/image"

export default function RoomsPage() {
  const [rooms, setRooms] = useState<ConferenceRoom[]>([])
  const [loading, setLoading] = useState(true)
  const [searchQuery, setSearchQuery] = useState("")
  const [user, setUser] = useState<any>(null)

  useEffect(() => {
    // Check if user is logged in
    const storedUser = localStorage.getItem("user")
    if (storedUser) {
      setUser(JSON.parse(storedUser))
    }

    // Fetch rooms
    apiClient
      .getRooms()
      .then(setRooms)
      .finally(() => setLoading(false))
  }, [])

  const handleLogout = () => {
    localStorage.removeItem("user")
    setUser(null)
  }

  const filteredRooms = rooms.filter(
    (room) =>
      room.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
      room.location.toLowerCase().includes(searchQuery.toLowerCase()),
  )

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
            <Link href="/rooms" className="text-sm font-medium text-primary">
              Browse Rooms
            </Link>
            <Link href="/my-bookings" className="text-sm font-medium hover:text-primary transition-colors">
              My Bookings
            </Link>
          </nav>
          <div className="flex items-center gap-4">
            {user ? (
              <>
                <span className="text-sm text-muted-foreground hidden md:inline">
                  {user.firstName} {user.lastName}
                </span>
                <Button variant="ghost" onClick={handleLogout}>
                  Sign Out
                </Button>
              </>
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
          <div className="mb-8">
            <h1 className="text-4xl font-bold mb-2">Conference Rooms</h1>
            <p className="text-muted-foreground">Find the perfect space for your next meeting</p>
          </div>

          {/* Search */}
          <div className="mb-8">
            <div className="relative max-w-md">
              <Search className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
              <Input
                placeholder="Search by room name or location..."
                className="pl-10"
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
              />
            </div>
          </div>

          {/* Rooms Grid */}
          {loading ? (
            <div className="text-center py-12">
              <p className="text-muted-foreground">Loading rooms...</p>
            </div>
          ) : (
            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
              {filteredRooms.map((room) => (
                <Card key={room.roomId} className="overflow-hidden flex flex-col">
                  <div className="aspect-video relative">
                    <Image src={room.imageUrl || "/placeholder.svg"} alt={room.name} fill className="object-cover" />
                    {room.available ? (
                      <Badge className="absolute top-3 right-3 bg-green-500">Available</Badge>
                    ) : (
                      <Badge variant="destructive" className="absolute top-3 right-3">
                        Booked
                      </Badge>
                    )}
                  </div>
                  <CardHeader>
                    <CardTitle className="text-xl">{room.name}</CardTitle>
                    <CardDescription className="flex items-center gap-4 text-sm">
                      <span className="flex items-center gap-1">
                        <MapPin className="h-3 w-3" />
                        {room.location}
                      </span>
                      <span className="flex items-center gap-1">
                        <Users className="h-3 w-3" />
                        {room.capacity} people
                      </span>
                    </CardDescription>
                  </CardHeader>
                  <CardContent className="flex-1">
                    <p className="text-sm text-muted-foreground mb-4">{room.description}</p>
                    <div className="flex flex-wrap gap-2">
                      {room.equipment.map((item) => (
                        <Badge key={item} variant="secondary" className="text-xs">
                          {item}
                        </Badge>
                      ))}
                    </div>
                  </CardContent>
                  <CardFooter>
                    <Link href={`/rooms/${room.roomId}`} className="w-full">
                      <Button className="w-full" disabled={!room.available}>
                        {room.available ? "View Details & Book" : "View Details"}
                      </Button>
                    </Link>
                  </CardFooter>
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
