---
title: What's That Game Called
emoji: 🎲
colorFrom: indigo
colorTo: pink
sdk: gradio
sdk_version: 6.33.0
app_file: app.py
pinned: false
short_description: Find a board game from a vague description using RAG
---

# 🎲 What's That Game Called?

An AI-powered board game finder that demonstrates **Retrieval-Augmented Generation (RAG)**.
Describe a game you remember, and the app retrieves matching games from a curated
knowledge base of 34 games played in India, then asks an LLM to explain its pick.

```
games.json ──► Embeddings ──► Retrieval ──► Context Augmentation ──► LLM Response
 (Step 1)       (Step 2)       (Step 3)          (Step 4)              (Step 5)
```

## Files

| File | Purpose |
|---|---|
| `app.py` | The whole RAG pipeline + Gradio UI, with each step labelled STEP 1-5 |
| `games.json` | The knowledge base: one record per game |
| `requirements.txt` | Python packages |

## Deploy on Hugging Face Spaces

1. Go to https://huggingface.co/new-space, choose **Gradio** as the SDK and **CPU basic (free)** hardware.
2. Upload `app.py`, `games.json`, `requirements.txt` and this `README.md` (Files → Add file → Upload files).
3. Create a token at https://huggingface.co/settings/tokens (type **Read** is enough; it needs the
   "Make calls to Inference Providers" permission if you create a fine-grained token).
4. In the Space go to **Settings → Variables and secrets → New secret**, name it `HF_TOKEN`, paste the token.
5. The Space rebuilds automatically. The first start takes 2-3 minutes while the embedding model downloads.

Without the `HF_TOKEN` secret the app still runs: Steps 1-4 work and the answer comes from the
top retrieved game instead of the LLM. That is a nice way to show students what the LLM adds.

**Change the LLM:** add a Space *variable* (not a secret) called `LLM_MODEL`, e.g.
`meta-llama/Llama-3.1-8B-Instruct` or `HuggingFaceH4/zephyr-7b-beta`.

## Run locally

```bash
pip install -r requirements.txt
export HF_TOKEN=hf_xxx      # optional
python app.py
```

## Classroom exercises

1. Untick **Use RAG** and compare the answer with and without retrieved context.
2. Move the **top-k** slider from 1 to 8 and watch the prompt in *Behind the scenes* grow.
3. Add a new game to `games.json` and ask about it.
4. Swap `EMBEDDING_MODEL` for `sentence-transformers/all-mpnet-base-v2` and compare the similarity scores.
