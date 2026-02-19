<%
  String errMsg=(String)request.getAttribute("errMsg");
	if(errMsg!=null)
	{
%>
<div class="alert alert-danger alert-dismissible fade show" role="alert">
  <strong>Error! </strong> <%=errMsg%>
  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
</div>
<%
		request.removeAttribute("errMsg");
	}
%>


<%
  String successMsg=(String)request.getAttribute("successMsg");
	if(successMsg!=null)
	{
%>
<div class="alert alert-success alert-dismissible fade show" role="alert">
  <%=successMsg%>
  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
</div>
<%
		request.removeAttribute("successMsg");
	}
%>