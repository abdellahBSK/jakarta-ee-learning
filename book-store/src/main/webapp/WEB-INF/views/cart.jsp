<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Store - Shopping Cart</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <!-- Custom CSS -->
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>

<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">
            <i class="fas fa-book"></i> Book Store
        </a>

        <button class="navbar-toggler" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/home">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/catalog">Catalog</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link active" href="${pageContext.request.contextPath}/cart">
                        <i class="fas fa-shopping-cart"></i> Cart
                        <span class="badge bg-light text-dark ms-1" id="cart-count">
                            ${totalItemCount != null ? totalItemCount : 0}
                        </span>
                    </a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<!-- Messages -->
<c:if test="${not empty sessionScope.successMessage}">
    <div class="alert alert-success alert-dismissible fade show m-3">
        <i class="fas fa-check-circle"></i> ${sessionScope.successMessage}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
    <c:remove var="successMessage" scope="session"/>
</c:if>

<c:if test="${not empty sessionScope.errorMessage}">
    <div class="alert alert-danger alert-dismissible fade show m-3">
        <i class="fas fa-exclamation-triangle"></i> ${sessionScope.errorMessage}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
    <c:remove var="errorMessage" scope="session"/>
</c:if>


<!-- Header -->
<section class="bg-light py-4">
    <div class="container d-flex justify-content-between align-items-center">
        <h2 class="mb-0"><i class="fas fa-shopping-cart"></i> Shopping Cart</h2>

        <c:if test="${totalItemCount > 0}">
            <p class="text-muted mb-0">${totalItemCount} item(s)</p>
        </c:if>
    </div>
</section>


<!-- Main Content -->
<section class="py-5">
    <div class="container">

        <c:choose>

            <!-- EMPTY CART -->
            <c:when test="${empty cartItems}">
                <div class="text-center py-5">
                    <i class="fas fa-shopping-cart fa-4x text-muted mb-3"></i>
                    <h3 class="text-muted">Your cart is empty</h3>
                    <p class="text-muted">Browse our store to get started!</p>

                    <a href="${pageContext.request.contextPath}/catalog" class="btn btn-primary btn-lg">
                        <i class="fas fa-book"></i> Browse Books
                    </a>
                </div>
            </c:when>

            <!-- CART WITH ITEMS -->
            <c:otherwise>

                <div class="row">

                    <!-- Left Side: Items -->
                    <div class="col-lg-8">

                        <div class="card shadow-sm">
                            <div class="card-body">

                                <c:forEach var="item" items="${cartItems}" varStatus="loop">

                                    <div class="row align-items-center ${loop.last ? '' : 'border-bottom pb-3 mb-3'}">

                                        <!-- Image -->
                                        <div class="col-md-2">
                                            <img src="${pageContext.request.contextPath}/assets/img/${item.book.imageUrl}"
                                                 alt="${item.book.title}"
                                                 class="img-fluid rounded"
                                                 style="max-height: 90px;"
                                                 onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/img/placeholder.jpg'">
                                        </div>

                                        <!-- Title -->
                                        <div class="col-md-4">
                                            <h6 class="mb-1 fw-bold">${item.book.title}</h6>
                                            <p class="text-muted small mb-1">by ${item.book.author}</p>
                                        </div>

                                        <!-- Price -->
                                        <div class="col-md-2 text-center fw-bold">
                                            $${item.book.price}
                                        </div>

                                        <!-- Quantity -->
                                        <div class="col-md-2">
                                            <form method="post" action="${pageContext.request.contextPath}/cart" class="d-flex">
                                                <input type="hidden" name="action" value="update">
                                                <input type="hidden" name="bookId" value="${item.book.id}">
                                                <input type="number" name="quantity"
                                                       value="${item.quantity}" min="0"
                                                       class="form-control form-control-sm me-2"
                                                       style="width:70px;">
                                                <button class="btn btn-outline-primary btn-sm">
                                                    <i class="fas fa-sync-alt"></i>
                                                </button>
                                            </form>
                                        </div>

                                        <!-- Total + Remove -->
                                        <div class="col-md-2 text-end">
                                            <p class="fw-bold mb-2">$${item.totalPrice}</p>

                                            <form method="post" action="${pageContext.request.contextPath}/cart">
                                                <input type="hidden" name="action" value="remove">
                                                <input type="hidden" name="bookId" value="${item.book.id}">
                                                <button class="btn btn-outline-danger btn-sm">
                                                    <i class="fas fa-trash"></i>
                                                </button>
                                            </form>
                                        </div>

                                    </div>

                                </c:forEach>

                            </div>
                        </div>

                        <!-- Clear Cart -->
                        <form method="post" action="${pageContext.request.contextPath}/cart" class="mt-3">
                            <input type="hidden" name="action" value="clear">
                            <button class="btn btn-outline-warning"
                                    onclick="return confirm('Clear your entire cart?')">
                                <i class="fas fa-trash-alt"></i> Clear Cart
                            </button>
                        </form>

                    </div>

                    <!-- Right Side: Summary -->
                    <div class="col-lg-4">

                        <div class="card shadow-sm">
                            <div class="card-header">
                                <h5 class="mb-0">Order Summary</h5>
                            </div>

                            <div class="card-body">
                                <div class="d-flex justify-content-between mb-2">
                                    <span>Items (${totalItemCount}):</span>
                                    <span>$${totalPrice}</span>
                                </div>

                                <div class="d-flex justify-content-between mb-2">
                                    <span>Shipping:</span>
                                    <span class="text-success">Free</span>
                                </div>

                                <hr>

                                <div class="d-flex justify-content-between">
                                    <strong>Total:</strong>
                                    <strong class="text-primary">$${totalPrice}</strong>
                                </div>

                                <button class="btn btn-success w-100 mt-3" disabled>
                                    <i class="fas fa-credit-card"></i> Checkout Coming Soon
                                </button>
                            </div>
                        </div>

                        <!-- Continue Shopping -->
                        <a href="${pageContext.request.contextPath}/catalog"
                           class="btn btn-outline-primary w-100 mt-3">
                            <i class="fas fa-arrow-left"></i> Continue Shopping
                        </a>

                    </div>

                </div>

            </c:otherwise>
        </c:choose>

    </div>
</section>

<!-- Footer -->
<footer class="bg-dark text-light py-4 mt-5">
    <div class="container text-center">
        <p>&copy; 2024 Book Store. All rights reserved.</p>
    </div>
</footer>

<!-- Scripts -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script>
    // Dynamically update cart bubble
    document.getElementById("cart-count").textContent = "${totalItemCount}";
</script>

</body>
</html>
