function maskEmail(email) {

  // find index of "@"
  const atIndex = email.indexOf("@");
  //find domain
  const domain = email.slice(atIndex);
  // find username
  const username = email.slice(0, atIndex);

  // 1st and last character of username
  const fChar = username[0];
  const lChar = username[username.length - 1];

  // create mask
  const mask = "*".repeat(username.length - 2);

  // combined
  return fChar + mask + lChar + domain

}

const email = "apple.pie@example.com";
console.log(maskEmail(email));