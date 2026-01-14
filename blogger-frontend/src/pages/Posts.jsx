import { useEffect, useState } from "react";
import api from "../api/axios";

export default function Posts() {
  const [posts, setPosts] = useState([]);

  useEffect(() => {
    api.get("/posts").then(res => setPosts(res.data));
  }, []);

  return (
    <div>
      <h2>Blog Posts</h2>
      {posts.map(p => (
        <div key={p.id}>
          <h3>{p.title}</h3>
          <p>{p.content}</p>
          <small>{p.author}</small>
        </div>
      ))}
    </div>
  );
}
