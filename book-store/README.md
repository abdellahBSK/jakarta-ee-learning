# Book Store Web Application

A modern, enterprise-level e-commerce bookstore built with Jakarta EE 10, featuring a clean architecture, Bootstrap 5 UI, and session-based shopping cart functionality.

## 🚀 Features

- **Modern Tech Stack**: Jakarta EE 10, Servlets, JSP, JSTL, Bootstrap 5, MySQL
- **Clean Architecture**: MVC pattern with service layer separation
- **Database Integration**: Full CRUD operations with MySQL
- **Responsive UI**: Mobile-first design with Bootstrap 5 components
- **Shopping Cart**: Session-based cart with add/remove/update functionality
- **Professional Design**: Modern typography, hover effects, and smooth animations
- **Error Handling**: Comprehensive validation and user feedback
- **Scalable Structure**: Well-organized packages and modular components

## 🏗️ Architecture

### Project Structure
```
book-store/
├── src/main/java/com/bookstore/
│   ├── controllers/          # Servlet controllers (MVC)
│   │   ├── HomeServlet.java
│   │   ├── CatalogServlet.java
│   │   ├── CartServlet.java
│   │   └── AddToCartServlet.java
│   ├── models/              # Domain models
│   │   ├── Book.java
│   │   ├── CartItem.java
│   │   └── ShoppingCart.java
│   ├── services/            # Business logic layer
│   │   └── BookService.java
│   └── dao/                 # Data access layer
│       └── BookRepository.java
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── views/           # JSP templates
│   │   │   ├── homepage.jsp
│   │   │   ├── catalog.jsp
│   │   │   └── cart.jsp
│   │   └── web.xml          # Deployment descriptor
│   ├── assets/              # Static resources
│   │   ├── css/style.css
│   │   └── img/
│   └── index.jsp            # Welcome page
└── pom.xml                  # Maven configuration
```

### Design Patterns
- **MVC Pattern**: Clear separation of concerns
- **Service Layer**: Business logic abstraction
- **Repository Pattern**: Data access abstraction
- **Session Management**: State management for shopping cart

## 🛠️ Technology Stack

- **Backend**: Jakarta EE 10 (Servlet API 6.0)
- **Frontend**: JSP, JSTL, Bootstrap 5, Font Awesome
- **Database**: MySQL 8.0+
- **Build Tool**: Maven 3.x
- **Server**: Tomcat 10+
- **Java Version**: 17+
- **Database**: Static data (ready for DB integration)

## 📋 Prerequisites

- Java 17 or higher
- Apache Maven 3.6+
- Apache Tomcat 10+
- MySQL 8.0+ (with a database named `bookstore`)
- Modern web browser

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd book-store
```

### 2. Build the Project
```bash
mvn clean compile
```

### 3. Package for Deployment
```bash
mvn clean package
```

### 4. Set Up Database
```bash
# Connect to MySQL
mysql -u root -p

# Run the database schema script
source database-schema.sql
```

**Database Configuration:**
- Database: `bookstore`
- User: `root` (update in `DBConnection.java` if different)
- Password: `adam2004` (update in `DBConnection.java` if different)

### 5. Update Database Configuration (if needed)
Edit `src/main/java/com/bookstore/utils/DBConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/bookstore";
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```

### 5. Alternative: Run with Maven Tomcat Plugin
```bash
# Add to pom.xml plugins section:
<plugin>
    <groupId>org.apache.tomcat.maven</groupId>
    <artifactId>tomcat7-maven-plugin</artifactId>
    <version>2.2</version>
    <configuration>
        <port>8080</port>
        <path>/book-store</path>
    </configuration>
</plugin>

# Then run:
mvn tomcat7:run
```

## 🎯 Usage

### Navigation
- **Home** (`/`): Welcome page with featured content
- **Catalog** (`/catalog`): Browse available books
- **Cart** (`/cart`): View and manage shopping cart

### Shopping Flow
1. **Browse Books**: Visit the catalog to see available titles
2. **Add to Cart**: Click "Add to Cart" on any book
3. **View Cart**: Check cart contents and update quantities
4. **Manage Items**: Increase/decrease quantities or remove items
5. **Clear Cart**: Remove all items at once

### Features Overview

#### Homepage
- Hero section with call-to-action
- Feature highlights (Wide Selection, Easy Shopping, Fast Delivery)
- Dynamic book count display from database
- Responsive navigation bar

#### Catalog Page
- Grid layout showcasing books from database
- Book cards with images, titles, authors, and prices
- "Add to Cart" functionality
- Success/error message feedback
- Cart count in navigation

#### Shopping Cart
- Detailed cart items table
- Quantity adjustment controls
- Individual item removal
- Cart total calculation
- Clear cart functionality
- Empty cart state handling

#### Database Operations
- **Read**: Retrieve all books, search by title, find by ID
- **Create**: Add new books to catalog
- **Update**: Modify existing book information
- **Delete**: Remove books from catalog
- **Count**: Get total number of books

## 🔧 Configuration

### Database Integration (Future Enhancement)
The application is designed for easy database integration:

1. Update `BookRepository.java` to use JPA/Hibernate
2. Add database configuration in `persistence.xml`
3. Update `pom.xml` with JPA dependencies
4. Modify service layer for database operations

### Session Configuration
Session timeout and cart persistence can be configured in `web.xml`:

```xml
<session-config>
    <session-timeout>30</session-timeout> <!-- minutes -->
</session-config>
```

## 🧪 Testing

### Manual Testing Checklist
- [ ] Homepage loads correctly
- [ ] Navigation works on all pages
- [ ] Catalog displays all books
- [ ] Add to cart functionality
- [ ] Cart count updates correctly
- [ ] Quantity updates work
- [ ] Item removal functions
- [ ] Clear cart works
- [ ] Responsive design on mobile
- [ ] Error messages display properly

### Sample Data
The application includes 6 sample books in the database:
- Clean Code by Robert C. Martin ($32.99)
- Effective Java by Joshua Bloch ($45.50)
- Design Patterns by Gang of Four ($55.00)
- Java Concurrency in Practice by Brian Goetz ($42.75)
- Head First Design Patterns by Eric Freeman ($38.25)
- Spring in Action by Craig Walls ($48.99)

## 🚀 Deployment

### Production Deployment
1. Build production WAR: `mvn clean package -Pproduction`
2. Configure Tomcat with proper JVM settings
3. Set up reverse proxy (nginx/apache) for static assets
4. Configure SSL certificates
5. Set up monitoring and logging

### Docker Deployment (Future)
```dockerfile
FROM tomcat:10-jdk17
COPY target/book-store.war /usr/local/tomcat/webapps/
EXPOSE 8080
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Code Standards
- Follow Java naming conventions
- Add comprehensive JavaDoc
- Write clean, readable code
- Include unit tests for new features
- Update documentation

## 📝 Future Enhancements

- [ ] User authentication and registration
- [ ] Database integration (MySQL/PostgreSQL)
- [ ] Payment gateway integration
- [ ] Order management system
- [ ] Admin panel for book management
- [ ] Search and filtering functionality
- [ ] Wishlist feature
- [ ] Email notifications
- [ ] REST API endpoints
- [ ] Docker containerization
- [ ] CI/CD pipeline

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Authors

- **Your Name** - *Initial work* - [YourGitHub](https://github.com/yourusername)

## 🙏 Acknowledgments

- Bootstrap 5 for responsive UI components
- Font Awesome for icons
- Jakarta EE community for excellent specifications
- Open source community for inspiration

---

**Happy Reading! 📚**