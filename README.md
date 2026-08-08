# BBQuadro

A simulation of the **BB84 Quantum Key Distribution (QKD)** protocol — one of the
foundational algorithms in quantum cryptography.

BB84 allows two parties to establish a shared secret key over a public channel,
with any eavesdropping attempt being physically detectable.

## Getting Started

**Prerequisites:** Java (JDK 8+)

```bash
# 1. Clone the repository
git clone https://github.com/<your-username>/BBQuadro.git
cd BBQuadro

# 2. Compile all sources
find . -name "*.java" | xargs javac

# 3. Run
java Main
```

## How It Works

*(Optional section — стоит добавить пару строк: кто такие Alice/Bob/Eve,
что симулируется — key exchange, eavesdropping detection, QBER и т.д.)*

## License

MIT
