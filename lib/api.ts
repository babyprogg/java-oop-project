// lib/api.ts - Mock API

export interface ConferenceRoom {
  roomId: string;
  name: string;
  location: string;
  capacity: number;
  description: string;
  equipment: string[];
  imageUrl: string;
  available: boolean;
}

export interface Booking {
  bookingId: string;
  userId: string;
  roomId: string;
  startTime: string;
  endTime: string;
  purpose: string;
  attendees: number;
  notes?: string;
  createdAt: string;
}

export interface User {
  userId: string;
  email: string;
  firstName: string;
  lastName: string;
}

// Mock данные
const mockRooms: ConferenceRoom[] = [
  {
    roomId: "1",
    name: "Executive Boardroom",
    location: "Floor 10, Building A",
    capacity: 12,
    description:
      "Spacious boardroom with premium amenities for executive meetings",
    equipment: [
      "Projector",
      "Video Conference",
      "Whiteboard",
      "Coffee Machine",
    ],
    imageUrl:
      "https://images.unsplash.com/photo-1497366216548-37526070297c?w=800",
    available: true,
  },
  {
    roomId: "2",
    name: "Innovation Hub",
    location: "Floor 5, Building B",
    capacity: 20,
    description:
      "Modern collaboration space with flexible seating arrangements",
    equipment: [
      "Smart TV",
      "Wireless Presentation",
      "Standing Desks",
      "Breakout Areas",
    ],
    imageUrl:
      "https://images.unsplash.com/photo-1497366811353-6870744d04b2?w=800",
    available: true,
  },
  {
    roomId: "3",
    name: "Small Meeting Room",
    location: "Floor 3, Building A",
    capacity: 6,
    description: "Cozy meeting room perfect for small team discussions",
    equipment: ["TV Screen", "Whiteboard", "Conference Phone"],
    imageUrl:
      "https://images.unsplash.com/photo-1497366754035-f200968a6e72?w=800",
    available: false,
  },
];

const mockBookings: Booking[] = [];

class APIClient {
  // Получить все залы
  async getRooms(): Promise<ConferenceRoom[]> {
    return new Promise((resolve) => {
      setTimeout(() => resolve([...mockRooms]), 500);
    });
  }

  // Получить зал по ID
  async getRoomById(id: string): Promise<ConferenceRoom | null> {
    return new Promise((resolve) => {
      setTimeout(() => {
        const room = mockRooms.find((r) => r.roomId === id);
        resolve(room || null);
      }, 300);
    });
  }

  // Создать бронирование
  async createBooking(data: {
    userId: string;
    roomId: string;
    startTime: string;
    endTime: string;
    purpose: string;
    attendees: number;
    notes?: string;
  }): Promise<Booking> {
    return new Promise((resolve) => {
      setTimeout(() => {
        const booking: Booking = {
          bookingId: `BK-${Date.now()}`,
          userId: data.userId,
          roomId: data.roomId,
          startTime: data.startTime,
          endTime: data.endTime,
          purpose: data.purpose,
          attendees: data.attendees,
          notes: data.notes,
          createdAt: new Date().toISOString(),
        };
        mockBookings.push(booking);
        resolve(booking);
      }, 500);
    });
  }

  // Получить бронирования пользователя
  async getUserBookings(userId: string): Promise<Booking[]> {
    return new Promise((resolve) => {
      setTimeout(() => {
        const userBookings = mockBookings.filter((b) => b.userId === userId);
        resolve(userBookings);
      }, 300);
    });
  }

  // Логин (mock)
  async login(email: string, password: string): Promise<User> {
    return new Promise((resolve, reject) => {
      setTimeout(() => {
        if (email && password) {
          const user: User = {
            userId: "user-123",
            email: email,
            firstName: "John",
            lastName: "Doe",
          };
          resolve(user);
        } else {
          reject(new Error("Invalid credentials"));
        }
      }, 500);
    });
  }

  // Регистрация (mock)
  async register(data: {
    email: string;
    password: string;
    firstName: string;
    lastName: string;
  }): Promise<User> {
    return new Promise((resolve) => {
      setTimeout(() => {
        const user: User = {
          userId: `user-${Date.now()}`,
          email: data.email,
          firstName: data.firstName,
          lastName: data.lastName,
        };
        resolve(user);
      }, 500);
    });
  }
}

export const apiClient = new APIClient();
