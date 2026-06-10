# FlatBuffer Data Strategy

## 1 Schema Design

See Flatbuffer Guidance for [Data Strategy](../Coding/Flatbuffer/Data-Strategy.md)

## 2 Pre-Compiled FlatBuffer Workflow

See Bash Guidance for [Pre Compiled Flatbuffer Workflow](../Coding/Bash/Pre-Compile-Flatbuffer.md)

## 3 Runtime Data Access (Zero-Copy)

See Kotlin Guidance for [Runtime Data Access](../Coding/Kotlin/Runtime-Data-Access.md)

**Key Point:** FlatBuffers are **read-only views** into binary data. No deserialization, no allocation.
