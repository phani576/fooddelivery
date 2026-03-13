<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<%@include file="styles.jsp"%>
</head>
<style>
.card {
	text-align: center;
	color: #fff;
	border-top-left-radius: 30px;
	border-top-right-radius: 30px;
	padding: 10px 20px;
	background-color: #000000bb;
	border: none;
	box-shadow: 2px 2px 10px #1b1b1b;
}

.card input {
	margin: 10px 0px;
	background-color: #222;
	border-radius: 10px;
	border: 2px solid #ffffff61;
}

.card input::placeholder {
	color: #ffffffa9;
	font-size: 1rem;
	font-family: Arial, Helvetica, sans-serif;
	font-weight: 600;
}

.user {
	background-color: rgb(255, 63, 63);
	color: #e1dede;
	margin: 20px 0px;
	font-size: 1.1rem;
	font-weight: 700;
	font-family: Arial, Helvetica, sans-serif;
	transform: 450ms;
}

.user:hover {
	color: #fff;
	background-color: red;
}

.card h1 {
	text-transform: uppercase;
	font-family: 'Gill Sans', 'Gill Sans MT', Calibri, 'Trebuchet MS',
		sans-serif;
	font-weight: 500;
}

.registration-banner {
	background-color: #111111f4;
}
</style>
<body>
	<div class="registration-banner">

		<div class="container">
			<div class="row justify-content-center">
				<div class="col-md-5">
					<div class="card">
						<h1>Registration</h1>
						<form action="register" method="post">
							<input type="text" class="form-control" placeholder="firstname" name="firstname"> 
							<input type="text" class="form-control" placeholder="lastname" name="lastname">
							<input type="text" class="form-control" placeholder="username" name="username"> 
							<input type="email" class="form-control" placeholder="email" name="email"> 
							<input type="password" class="form-control" placeholder="password" name="password"> 
							<input type="password" class="form-control" placeholder="confirm_password" name="confirm_password">
							<button type="submit" class="btn user">register</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

</body>
</html>