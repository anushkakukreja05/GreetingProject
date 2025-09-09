<%@page import="org.example.SavingsAccount"%>
<%
SavingsAccount savAcc = new SavingsAccount();
savAcc.deposit(5000);
%>
<h2>The balance is <%=savAcc.getBalance() %></h2>