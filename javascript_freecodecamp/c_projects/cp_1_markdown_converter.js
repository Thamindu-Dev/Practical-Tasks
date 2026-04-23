const markdownInput = document.getElementById("markdown-input");
const htmlOutput = document.getElementById("html-output");
const preview = document.getElementById("preview");

function convertMarkdown() {
  let text = markdownInput.value;

  let htmlContent = text
    .replace(/^\s*### (.*$)/gim, "<h3>$1</h3>")
    .replace(/^\s*## (.*$)/gim, "<h2>$1</h2>")
    .replace(/^\s*# (.*$)/gim, "<h1>$1</h1>")

    .replace(/\*\*(.*?)\*\*/gim, "<strong>$1</strong>")
    .replace(/__(.*?)__/gim, "<strong>$1</strong>")
    
    .replace(/\*(.*?)\*/gim, "<em>$1</em>")
    .replace(/_(.*?)_/gim, "<em>$1</em>")
    
    .replace(/!\[(.*?)\]\((.*?)\)/gim, `<img alt="$1" src="$2">`)
    
    .replace(/\[(.*?)\]\((.*?)\)/gim, `<a href="$2">$1</a>`)
    
    .replace(/^\s*>\s*(.*$)/gim, `<blockquote>$1</blockquote>`);

  htmlOutput.textContent = htmlContent;
  preview.innerHTML = htmlContent;
  return htmlContent;

}


markdownInput.addEventListener("input", convertMarkdown);