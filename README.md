# java-features
Examples of various java features with descriptive explanations

### Bitwise Operations
- Regular arithmetic operations cannot operate on single bits because they work on an entire _word_ at once. The result depends on the numerical value of the whole word, not the value of each bit individually. In other words, the result of an operation on bits at a position in the operands also depends on the carry propagated from the right of that position.
- Bitwise operators still work on the entire word but the result depends only on the 2 bits on that exact position. No carry propagation.

![Bitwise Operations](src/main/resources/BitwiseOperators.png)
#### Terminology
- _Word_ - The no. of bits a CPU is designed to work with at once. It's the processor's natural unit of data.   
  E.g. A 16-bit CPU works with word of size 16 bits.  
- 