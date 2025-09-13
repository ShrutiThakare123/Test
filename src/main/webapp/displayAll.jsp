<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <title>Bootstrap Example</title>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
  <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>
</head>
<body>

<div class="container">
  <table class="table table-striped">
    <thead>
      <tr>
         <th> Doctor ID</th>
        <th> Name</th>
        <th> Degree</th>
        <th> Experience</th>
        <th> Speciality</th>
        <th> Age</th>
        <th> AvailableTime</th>
        <th> fee</th>
      </tr>
    </thead>
    <tbody>
    
    <c:forEach items="${doctors_datalist}" var="d">
     <tr>
       <td>${d.id}</td>
       <td>${d.name}</td>
       <td>${d.degree}</td>
       <td>${d.experience}</td>
       <td>${d.speciality}</td>
       <td>${d.age}</td>
       <td>${d.availabletime}</td>
       <td>${d.fee}</td>
     </tr>
</c:forEach>

    
    </tbody>
  </table>
</div>

</body>
</html>


