<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action ="/NewMemPjt/modify_confirm.mem" method ="post">
			
			<input type="text" name="memId" placeholder="Input ID">
			<input type="password" name="memPw" placeholder="Input New PW">
			<input type="email" name="memMail" placeholder="Input New MAIL">			
			<input type="submit" value="MODIFY">
			<input type="reset" value="RESET">
			
	</form>

</body>
</html>