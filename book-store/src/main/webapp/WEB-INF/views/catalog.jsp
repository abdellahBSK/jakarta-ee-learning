<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Store - Catalog</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <!-- Custom CSS -->
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">
            <i class="fas fa-book"></i> Book Store
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/home">Home</a></li>
                <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/catalog">Catalog</a></li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/cart">
                        <i class="fas fa-shopping-cart"></i> Cart
                        <span class="badge bg-light text-dark ms-1" id="cart-count">
                            ${sessionScope.cartItemCount != null ? sessionScope.cartItemCount : 0}
                        </span>
                    </a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<!-- HEADER -->
<section class="bg-light py-4">
    <div class="container d-flex justify-content-between">
        <h1 class="h3">Book Catalog</h1>
        <p class="text-muted mb-0">${books.size()} books available</p>
    </div>
</section>

<!-- CATALOG -->
<section class="py-5">
    <div class="container">

        <!-- If empty -->
        <c:if test="${empty books}">
            <div class="text-center py-5">
                <i class="fas fa-book-open fa-4x text-muted mb-3"></i>
                <h3 class="text-muted">No books available</h3>
            </div>
        </c:if>

        <!-- If not empty -->
        <c:if test="${not empty books}">
            <div class="row g-4">

                <c:forEach var="book" items="${books}">

                    <div class="col-lg-4 col-md-6">
                        <div class="card h-100 shadow-sm">

                            <!-- IMAGE (SAFE FALLBACK HANDLED) -->
                            <div class="card-img-top bg-light d-flex align-items-center justify-content-center" style="height: 250px;">
                                <img 
                                    class="img-fluid"
                                    style="max-height: 200px; max-width: 150px;"
                                    alt="${book.title}"

                                    <c:choose>
                                        <!-- If imageUrl exists -->
                                        <c:when test="${not empty book.imageUrl}">
                                            src="${pageContext.request.contextPath}/assets/img/${book.imageUrl}"
                                        </c:when>

                                        <!-- If no image -->
                                        <c:otherwise>
                                            src="${pageContext.request.contextPath}/assets/img/placeholder.png"
                                        </c:otherwise>
                                    </c:choose>

                                    onerror="
                                        this.onerror=null; 
                                        this.src='${pageContext.request.contextPath}/assets/img/placeholder.png';
                                    "
                                >
                            </div>

                            <!-- DETAILS -->
                            <div class="card-body d-flex flex-column">
                                <h5 class="card-title">${book.title}</h5>
                                <h6 class="card-subtitle mb-2 text-muted">by ${book.author}</h6>

                                <p class="card-text flex-grow-1">${book.description}</p>

                                <div class="mt-auto">
                                    <div class="d-flex justify-content-between align-items-center mb-3">
                                        <span class="h5 text-primary">$${book.price}</span>
                                        <small class="text-muted">ID: ${book.id}</small>
                                    </div>

                                    <!-- Add to cart -->
                                    <form method="post" action="${pageContext.request.contextPath}/add-to-cart">
                                        <input type="hidden" name="bookId" value="${book.id}">
                                        <button class="btn btn-primary w-100">
                                            <i class="fas fa-cart-plus"></i> Add to Cart
                                        </button>
                                    </form>
                                </div>

                            </div>
                        </div>
                    </div>

                </c:forEach>

            </div>
        </c:if>

    </div>
</section>

<!-- FOOTER -->
<footer class="bg-dark text-light py-4 mt-5">
    <div class="container text-center">
        <p>&copy; 2024 Book Store. All rights reserved.</p>
    </div>
</footer>

<!-- JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
