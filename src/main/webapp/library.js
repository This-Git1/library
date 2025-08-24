const baseUrl = '/library/books';

export async function getAllBooks() {
    const res = await fetch(baseUrl);
    const data = await res.json();
    document.getElementById('allBooks').textContent = JSON.stringify(data, null, 2);
}

export async function getBookById() {
    const id = document.getElementById('getBookId').value;
    const res = await fetch(`${baseUrl}/${id}`);
    if (res.ok) {
        const data = await res.json();
        document.getElementById('bookById').textContent = JSON.stringify(data, null, 2);
    } else {
        document.getElementById('bookById').textContent = 'Book not found';
    }
}

export async function addBook() {
    const title = document.getElementById('addTitle').value;
    const author = document.getElementById('addAuthor').value;
    const genre = document.getElementById('addGenre').value;

    const res = await fetch(baseUrl, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({title, author, genre})
    });

    const data = await res.json();
    document.getElementById('addResult').textContent = JSON.stringify(data, null, 2);
}

export async function deleteBook() {
    const id = document.getElementById('deleteBookId').value;
    const res = await fetch(`${baseUrl}/${id}`, { method: 'DELETE' });
    if (res.ok) {
        document.getElementById('deleteResult').textContent = 'Book deleted successfully';
    } else {
        document.getElementById('deleteResult').textContent = 'Book not found';
    }
}
