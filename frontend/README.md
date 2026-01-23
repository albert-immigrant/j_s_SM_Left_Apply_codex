# Leave Request Management - Angular Frontend

This is the Angular 8 frontend application for the Leave Request Management system.

## Prerequisites

- Node.js (version 10.x or higher)
- npm (version 6.x or higher)
- Angular CLI 8.x

## Installation

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

## Development

Run the development server:
```bash
npm start
```

The application will be available at `http://localhost:4200`

The development server is configured with a proxy to forward API requests to the Spring Boot backend running on `http://localhost:8080`.

## Building for Production

Build the application:
```bash
npm run build
```

The build artifacts will be stored in the `dist/left-apply-frontend` directory.

## Features

- **Leave Request List**: View all leave requests with their current status
- **Apply for Leave**: Submit new leave requests with validation
- **Audit Actions**: L1 and L2 managers can approve or reject leave requests
- **Cancel Requests**: Users can cancel their pending leave requests

## Project Structure

```
frontend/
├── src/
│   ├── app/
│   │   ├── components/
│   │   │   ├── leave-list/       # List all leave requests
│   │   │   ├── leave-apply/      # Apply for new leave
│   │   │   └── leave-audit/      # Audit leave requests (L1/L2)
│   │   ├── models/               # TypeScript interfaces
│   │   ├── services/             # API service
│   │   ├── app.component.*       # Root component
│   │   ├── app.module.ts         # Root module
│   │   └── app-routing.module.ts # Routing configuration
│   ├── environments/             # Environment configurations
│   ├── index.html
│   ├── main.ts
│   ├── polyfills.ts
│   └── styles.css
├── angular.json                  # Angular CLI configuration
├── package.json                  # Dependencies
├── proxy.conf.json              # Proxy configuration for API
└── tsconfig.json                # TypeScript configuration
```

## API Integration

The frontend communicates with the Spring Boot backend API at:
- Development: `http://localhost:8080/api`
- Production: Configured via `environment.prod.ts`

## CORS Configuration

The Spring Boot backend has been configured to allow CORS requests from the Angular frontend.
