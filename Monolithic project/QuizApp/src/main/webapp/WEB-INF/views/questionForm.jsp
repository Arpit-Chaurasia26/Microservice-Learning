<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Document</title>
</head>
<body>

  <h1>Submit a question for the quiz</h1>

  <form action="/question/addQuestion" method="post">
    <table>
      <tr>
        <td>Enter Category: </td>
        <td><input type="text" name="category"></td>
      </tr>
      <tr>
        <td>Enter Difficulty Level: </td>
        <td><input type="text" name="difficultylevel"></td>
      </tr>
      <tr>
        <td>Enter Option 1: </td>
        <td><input type="text" name="option1"></td>
      </tr>
      <tr>
        <td>Enter Option 2: </td>
        <td><input type="text" name="option2"></td>
      </tr>
      <tr>
        <td>Enter Option 3: </td>
        <td><input type="text" name="option3"></td>
      </tr>
      <tr>
        <td>Enter Option 4: </td>
        <td><input type="text" name="option4"></td>
      </tr>
      <tr>
        <td>Enter Question Title: </td>
        <td><input type="text" name="question_title"></td>
      </tr>
      <tr>
        <td>Enter Right Answer: </td>
        <td><input type="text" name="right_answer"></td>
      </tr>
      <tr><td><input type="submit"></td></tr>
    </table>
  </form>


  <h2>Delete a question from the list</h2>

  <form action="/question/deleteQuestion" method="post">
    <input type="number" name="id">
    <input type="submit">
  </form>

  <h2>Update a question in the list</h2>

  <form action="/question/updateQuestion" method="post">
    <table>
      <tr>
        <td>Enter Id: </td>
        <td><input type="number" name="id"></td>
      </tr>
      <tr>
        <td>Enter Category: </td>
        <td><input type="text" name="category"></td>
      </tr>
      <tr>
        <td>Enter Difficulty Level: </td>
        <td><input type="text" name="difficultylevel"></td>
      </tr>
      <tr>
        <td>Enter Option 1: </td>
        <td><input type="text" name="option1"></td>
      </tr>
      <tr>
        <td>Enter Option 2: </td>
        <td><input type="text" name="option2"></td>
      </tr>
      <tr>
        <td>Enter Option 3: </td>
        <td><input type="text" name="option3"></td>
      </tr>
      <tr>
        <td>Enter Option 4: </td>
        <td><input type="text" name="option4"></td>
      </tr>
      <tr>
        <td>Enter Question Title: </td>
        <td><input type="text" name="question_title"></td>
      </tr>
      <tr>
        <td>Enter Right Answer: </td>
        <td><input type="text" name="right_answer"></td>
      </tr>
      <tr><td><input type="submit"></td></tr>
    </table>
  </form>

</body>
</html>