# Address CEP API Application

## 🏘️ What is CEP?
CEP is very similar to the Eir code in Ireland. <br>
Through CEP streets are sorted and catalogued. Minor difference is with CEP you are able to find information such as name of the street, state, country, etc, but not the number of the residence.
Therefore, in a street with 10 houses all of them share the same CEP, but have different house numbers.

CEP Examples:
* 01310-200 - MASP Museum
* 01310-200 - Best Restaurant of São Paulo (Different Place, same street as above)
* 05072-030 - One of the biggest Street Market of Brazil
* 13299-602 - Water Park

Additional Info:
* logradouro -> street
* complemento -> complement (could be point of reference or range of numbers, etc)
* localidade -> city
* uf -> state

## 🎯 About
The goal of the project is to receive a CEP provided by the User and display the information regarding the name of the street, the complement, the city and the state.
On this project I was able to learn how API are consumed from an external website, and I was able to learn about the Gson library.

## 🚀 Project Details
For this project, Gson Library was used.<br>
Firstly, the User will be prompted to provide the CEP to be consulted.<br>
The Class CEPConsulation will receive this CEP, it will go to a website that has the information to be fetched, and will save the information using Gson. <br>
The application will then create a new instance of the class FileCreator. <br>
This class will consume the Gson created for the CEP and will save all the info in a new file. <br>
The application will also print the information that was fetched from the CEP provided.

## 🤖 Technologies
<div>
    <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
</div>

