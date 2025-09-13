<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
      <tr>
        <td>${doctors_data.id}</td>
        <td>${doctors_data.name }</td>
        <td>${doctors_data.degree }</td>
        <td>${doctors_data.experience}</td>
        <td>${doctors_data.speciality }</td>
        <td>${doctors_data.age}</td>
        <td>${doctors_data.availabletime }</td>
        <td>${doctors_data.fee}</td>
      </tr>
    
    </tbody>
  </table>
</div>

</body>
</html>
