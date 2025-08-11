# xor-bitcoin-identifier

## Descriere / Description

Proiect Java care creează o cheie privată binară și generează un identificator de tranzacție prin aplicarea operației XOR între cheia privată și o cheie publică introdusă de utilizator.

Java project that creates a binary private key and generates a transaction identifier by applying XOR operation between the private key and a user-provided public key.

## Funcționalități / Features

- Creare fișier binar `cheie_privata.bin` cu 128 bytes incrementali  
- Citire fișier `cheie_privata.bin` și validare lungime  
- Introducerea unei chei publice în format hexazecimal (256 caractere)  
- Conversie cheie publică din hex în bytes  
- Calcul XOR între cheia privată și cheia publică  
- Salvarea rezultatului XOR într-un fișier `identificator_tranzactie.bin`  
- Mesaje de eroare pentru input invalid și probleme de fișiere  

- Creates a binary file `cheie_privata.bin` with 128 incremental bytes  
- Reads and validates the length of the private key file  
- Accepts a public key input in hexadecimal format (256 characters)  
- Converts the public key from hex to bytes  
- Performs XOR operation between private and public keys  
- Saves XOR result to `identificator_tranzactie.bin`  
- Displays error messages for invalid input and file issues  

## Fișier Java / Java file

- XORBitcoinBin.java