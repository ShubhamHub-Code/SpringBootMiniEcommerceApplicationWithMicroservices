# SpringBootMiniEcommerceApplicationWithMicroservices

All Actuator Endpoints	http://localhost:2025/actuator	Lists all available management endpoints
Health Check	http://localhost:2025/actuator/health	Shows "status": "UP" when app is healthy
Detailed Health Info	http://localhost:2025/actuator/health?showDetails=true	Shows all subsystem statuses (Gateway, Discovery, CircuitBreaker, etc.)
Application Info	http://localhost:2025/actuator/info	Displays app name, version, description (if configured)