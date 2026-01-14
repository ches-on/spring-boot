import { useState } from "react";
import api from "../api/axios";

export default function CreatePost() {
  const [title, setTitle] = useState("");
  const [content, setContent] = useState("");

  const submit = async () => {
    await api.post("/posts", { title, content });
    alert("Post created");
  };

  return (
    <div>
      <h2>Create Post</h2>
      <input placeholder="Title" onChange={e => setTitle(e.target.value)} />
      <textarea placeholder="Content" onChange={e => setContent(e.target.value)} />
      <button onClick={submit}>Publish</button>
    </div>
  );
}
