import { Button } from "@/components/ui/button";
import {
  Card,
  CardContent,
  CardDescription,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import {
  Calendar,
  Clock,
  Building2,
  Users,
  LayoutGrid,
  Video,
  Wifi,
  Coffee,
} from "lucide-react";
import Link from "next/link";

export default function HomePage() {
  return (
    <div className="flex flex-col min-h-screen">
      {/* Header */}
      <header className="sticky top-0 z-50 w-full border-b bg-background/95 backdrop-blur supports-[backdrop-filter]:bg-background/60">
        <div className="container flex h-16 items-center justify-between">
          <div className="flex items-center gap-2">
            <Building2 className="h-6 w-6 text-primary" />
            <span className="text-xl font-semibold">ConferenceBook</span>
          </div>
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
            <Link
              href="/about"
              className="text-sm font-medium hover:text-primary transition-colors"
            >
              About
            </Link>
          </nav>
          <div className="flex items-center gap-4">
            <Link href="/login">
              <Button variant="ghost">Sign In</Button>
            </Link>
            <Link href="/rooms">
              <Button>Book Now</Button>
            </Link>
          </div>
        </div>
      </header>

      {/* Hero Section */}
      <section className="py-20 md:py-32 bg-gradient-to-b from-background to-secondary/20">
        <div className="container">
          <div className="max-w-3xl mx-auto text-center space-y-6">
            <h1 className="text-4xl md:text-6xl font-bold tracking-tight text-balance">
              Smart Meeting Spaces for{" "}
              <span className="text-primary">Modern Teams</span>
            </h1>
            <p className="text-lg md:text-xl text-muted-foreground text-balance max-w-2xl mx-auto">
              Streamline your office space management. Book conference rooms
              instantly, check real-time availability, and manage all your
              meeting spaces from one powerful platform.
            </p>
            <div className="flex flex-col sm:flex-row gap-4 justify-center pt-4">
              <Link href="/rooms">
                <Button size="lg" className="w-full sm:w-auto">
                  Book a Room
                  <Calendar className="ml-2 h-4 w-4" />
                </Button>
              </Link>
              <Link href="/rooms">
                <Button
                  size="lg"
                  variant="outline"
                  className="w-full sm:w-auto bg-transparent"
                >
                  View All Rooms
                </Button>
              </Link>
            </div>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-20 bg-background">
        <div className="container">
          <div className="text-center mb-12">
            <h2 className="text-3xl font-bold mb-4">Everything You Need</h2>
            <p className="text-muted-foreground max-w-2xl mx-auto">
              Professional conference rooms equipped with modern amenities for
              productive meetings
            </p>
          </div>

          <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
            <Card>
              <CardHeader>
                <div className="h-12 w-12 rounded-lg bg-primary/10 flex items-center justify-center mb-4">
                  <Calendar className="h-6 w-6 text-primary" />
                </div>
                <CardTitle>Instant Booking</CardTitle>
                <CardDescription>
                  Reserve conference rooms in seconds with real-time
                  availability checking and instant confirmation.
                </CardDescription>
              </CardHeader>
            </Card>

            <Card>
              <CardHeader>
                <div className="h-12 w-12 rounded-lg bg-accent/10 flex items-center justify-center mb-4">
                  <LayoutGrid className="h-6 w-6 text-accent" />
                </div>
                <CardTitle>Flexible Spaces</CardTitle>
                <CardDescription>
                  From small huddle rooms to large conference halls, find the
                  perfect space for any meeting size.
                </CardDescription>
              </CardHeader>
            </Card>

            <Card>
              <CardHeader>
                <div className="h-12 w-12 rounded-lg bg-primary/10 flex items-center justify-center mb-4">
                  <Video className="h-6 w-6 text-primary" />
                </div>
                <CardTitle>Tech-Enabled</CardTitle>
                <CardDescription>
                  All rooms feature video conferencing, wireless presentation,
                  and premium audio systems.
                </CardDescription>
              </CardHeader>
            </Card>

            <Card>
              <CardHeader>
                <div className="h-12 w-12 rounded-lg bg-accent/10 flex items-center justify-center mb-4">
                  <Clock className="h-6 w-6 text-accent" />
                </div>
                <CardTitle>Real-Time Updates</CardTitle>
                <CardDescription>
                  Get instant notifications about your bookings and automatic
                  reminders before meetings.
                </CardDescription>
              </CardHeader>
            </Card>

            <Card>
              <CardHeader>
                <div className="h-12 w-12 rounded-lg bg-primary/10 flex items-center justify-center mb-4">
                  <Users className="h-6 w-6 text-primary" />
                </div>
                <CardTitle>Team Collaboration</CardTitle>
                <CardDescription>
                  Share booking details with team members and sync seamlessly
                  with your calendar.
                </CardDescription>
              </CardHeader>
            </Card>

            <Card>
              <CardHeader>
                <div className="h-12 w-12 rounded-lg bg-accent/10 flex items-center justify-center mb-4">
                  <Wifi className="h-6 w-6 text-accent" />
                </div>
                <CardTitle>Premium Amenities</CardTitle>
                <CardDescription>
                  High-speed WiFi, whiteboards, refreshments, and all the
                  essentials for productive meetings.
                </CardDescription>
              </CardHeader>
            </Card>
          </div>
        </div>
      </section>

      {/* Stats Section */}
      <section className="py-20 bg-primary text-primary-foreground">
        <div className="container">
          <div className="grid md:grid-cols-3 gap-8 text-center">
            <div>
              <div className="text-5xl font-bold mb-2">5,000+</div>
              <div className="text-lg opacity-90">Meetings Hosted</div>
            </div>
            <div>
              <div className="text-5xl font-bold mb-2">50+</div>
              <div className="text-lg opacity-90">Conference Rooms</div>
            </div>
            <div>
              <div className="text-5xl font-bold mb-2">99%</div>
              <div className="text-lg opacity-90">Uptime Guarantee</div>
            </div>
          </div>
        </div>
      </section>

      {/* Room Types Preview */}
      <section className="py-20 bg-background">
        <div className="container">
          <div className="text-center mb-12">
            <h2 className="text-3xl font-bold mb-4">Our Conference Rooms</h2>
            <p className="text-muted-foreground max-w-2xl mx-auto">
              Professional spaces designed for every type of meeting
            </p>
          </div>

          <div className="grid md:grid-cols-3 gap-6">
            <Card className="overflow-hidden">
              <div className="aspect-video bg-gradient-to-br from-primary/20 to-accent/20 flex items-center justify-center">
                <Building2 className="h-16 w-16 text-primary/40" />
              </div>
              <CardHeader>
                <CardTitle>Executive Boardrooms</CardTitle>
                <CardDescription>
                  Premium spaces for leadership meetings and presentations.
                  Capacity: 15-25 people.
                </CardDescription>
              </CardHeader>
            </Card>

            <Card className="overflow-hidden">
              <div className="aspect-video bg-gradient-to-br from-accent/20 to-primary/20 flex items-center justify-center">
                <Users className="h-16 w-16 text-accent/40" />
              </div>
              <CardHeader>
                <CardTitle>Team Meeting Rooms</CardTitle>
                <CardDescription>
                  Collaborative spaces perfect for team discussions and
                  workshops. Capacity: 8-15 people.
                </CardDescription>
              </CardHeader>
            </Card>

            <Card className="overflow-hidden">
              <div className="aspect-video bg-gradient-to-br from-primary/20 to-accent/20 flex items-center justify-center">
                <Coffee className="h-16 w-16 text-primary/40" />
              </div>
              <CardHeader>
                <CardTitle>Huddle Rooms</CardTitle>
                <CardDescription>
                  Cozy spaces for quick sync-ups and one-on-ones. Capacity: 4-8
                  people.
                </CardDescription>
              </CardHeader>
            </Card>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-20 bg-background">
        <div className="container">
          <Card className="border-2">
            <CardContent className="p-12 text-center">
              <h2 className="text-3xl font-bold mb-4">
                Ready to Book Your Meeting Space?
              </h2>
              <p className="text-muted-foreground mb-8 max-w-2xl mx-auto">
                Join hundreds of teams using ConferenceBook to manage their
                meeting spaces efficiently. Start booking today.
              </p>
              <Link href="/rooms">
                <Button size="lg">Browse Available Rooms</Button>
              </Link>
            </CardContent>
          </Card>
        </div>
      </section>

      {/* Footer */}
      <footer className="border-t py-12 bg-muted/30">
        <div className="container">
          <div className="grid md:grid-cols-4 gap-8">
            <div>
              <div className="flex items-center gap-2 mb-4">
                <Building2 className="h-5 w-5 text-primary" />
                <span className="font-semibold">ConferenceBook</span>
              </div>
              <p className="text-sm text-muted-foreground">
                Smart meeting space management for modern offices.
              </p>
            </div>
            <div>
              <h3 className="font-semibold mb-4">Product</h3>
              <ul className="space-y-2 text-sm text-muted-foreground">
                <li>
                  <Link href="/rooms" className="hover:text-primary">
                    Browse Rooms
                  </Link>
                </li>
                <li>
                  <Link href="/my-bookings" className="hover:text-primary">
                    My Bookings
                  </Link>
                </li>
                <li>
                  <Link href="/features" className="hover:text-primary">
                    Features
                  </Link>
                </li>
              </ul>
            </div>
            <div>
              <h3 className="font-semibold mb-4">Company</h3>
              <ul className="space-y-2 text-sm text-muted-foreground">
                <li>
                  <Link href="/about" className="hover:text-primary">
                    About Us
                  </Link>
                </li>
                <li>
                  <Link href="/contact" className="hover:text-primary">
                    Contact
                  </Link>
                </li>
                <li>
                  <Link href="/support" className="hover:text-primary">
                    Support
                  </Link>
                </li>
              </ul>
            </div>
            <div>
              <h3 className="font-semibold mb-4">Legal</h3>
              <ul className="space-y-2 text-sm text-muted-foreground">
                <li>
                  <Link href="/privacy" className="hover:text-primary">
                    Privacy Policy
                  </Link>
                </li>
                <li>
                  <Link href="/terms" className="hover:text-primary">
                    Terms of Service
                  </Link>
                </li>
              </ul>
            </div>
          </div>
          <div className="border-t mt-8 pt-8 text-center text-sm text-muted-foreground">
            <p>&copy; 2025 ConferenceBook. All rights reserved.</p>
          </div>
        </div>
      </footer>
    </div>
  );
}
