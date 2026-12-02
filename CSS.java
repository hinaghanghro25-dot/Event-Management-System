{
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: Arial, sans-serif;
    scroll-behavior: smooth;
}

body {
    background: #fff5fa;
    color: #333;
}

header {
    background: #8e245f;
    padding: 18px 7%;
    color: white;
}

nav {
    display: flex;
    justify-content: space-between;
    align-items: center;
    flex-wrap: wrap;
    gap: 15px;
}

nav h2 {
    font-size: 28px;
}

nav ul {
    display: flex;
    list-style: none;
    gap: 20px;
    flex-wrap: wrap;
}

nav a {
    color: white;
    text-decoration: none;
    font-weight: bold;
}

nav a:hover {
    color: #ffd1e8;
}

.hero {
    min-height: 450px;
    background: linear-gradient(#0007, #0007),
    url("https://images.unsplash.com/photo-1519167758481-83f550bb49b3?w=1400")
    center/cover;
    display: flex;
    justify-content: center;
    align-items: center;
    text-align: center;
    color: white;
    padding: 30px;
}

.hero h1 {
    font-size: 45px;
    margin-bottom: 15px;
}

.hero p {
    font-size: 20px;
    margin-bottom: 15px;
}

.btn {
    display: inline-block;
    background: #ed70a9;
    color: white;
    padding: 13px 25px;
    border-radius: 25px;
    text-decoration: none;
    margin-top: 15px;
}

section {
    padding: 60px 8%;
    text-align: center;
}

section h2 {
    color: #a12c6c;
    font-size: 30px;
    margin-bottom: 25px;
}

#about p {
    max-width: 700px;
    margin: auto;
    line-height: 1.8;
}

.services-container {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(190px, 1fr));
    gap: 20px;
}

.service {
    background: white;
    padding: 35px 15px;
    border-radius: 15px;
    box-shadow: 0 4px 15px #0001;
    font-size: 35px;
    transition: 0.3s;
}

.service:hover {
    transform: translateY(-8px);
    background: #ffe0ef;
}

.service h3 {
    font-size: 18px;
    margin-top: 15px;
    color: #8e245f;
}

#booking {
    background: #ffe7f1;
}

form {
    max-width: 550px;
    margin: auto;
    display: flex;
    flex-direction: column;
    gap: 15px;
}

input, select, textarea {
    padding: 14px;
    border: 1px solid #d9a1bc;
    border-radius: 8px;
    font-size: 16px;
    width: 100%;
}

textarea {
    min-height: 100px;
}

button {
    background: #8e245f;
    color: white;
    border: none;
    padding: 15px;
    border-radius: 8px;
    font-size: 17px;
    cursor: pointer;
}

button:hover {
    background: #c04482;
}

#contact p {
    margin: 15px;
}

footer {
    background: #8e245f;
    color: white;
    text-align: center;
    padding: 20px;
}

@media(max-width: 600px) {
    nav {
        flex-direction: column;
    }

    nav ul {
        justify-content: center;
        gap: 12px;
    }

    .hero h1 {
        font-size: 32px;
    }
}

