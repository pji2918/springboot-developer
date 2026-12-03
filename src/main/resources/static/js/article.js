const id = document.querySelector("#article-id").value;
const deleteButton = document.querySelector("#delete-btn");

if (deleteButton) {
    deleteButton.addEventListener("click", async () => {
        const req = await fetch(`/api/articles/${id}`, {
            method: "DELETE",
        });

        if (req.ok) {
            alert("삭제가 완료되었습니다.");
            location.replace("/articles");
        }
    });
}
