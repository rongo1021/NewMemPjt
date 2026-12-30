<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
	
		<form action ="/NewMemPjt/signup_confirm.mem" method ="post">
			
			<input type="text" name="memId" placeholder="Input ID">
			<input type="password" name="memPw" placeholder="Input PW">
			<input type="email" name="memMail" placeholder="Input MAIL">
			<input type="submit" value="SIGNUP">
			<input type="reset" value="RESET">
			
		</form>
		
	</body>
</html>