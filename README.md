# Blackjack Application Installation Manual

 ## Prerequisites

Before setting up, ensure you have the following installed:

- **Java Development Kit (JDK)** 
- **Apache Maven**
- **Node.js**
- **Git** for version control
- **IntelliJ IDEA** or your own IDE

## Download/Clone Source Code

Clone the repository to your local machine using Git:

*This installation manual assumes you are using IntelliJ IDEA, if you are using a different IDE it may differ on how to setup.*

- [ ] Launch IntelliJ IDEA
- [ ] Click "File" -> New -> Project from Version Control
- [ ] Copy link from Gitlab "Clone" -> Clone with HTTPS
- [ ] Put the link in URL and clone.

## Frontend configuration

Head to terminal and input the following commands:
```
cd blackJack
cd front-end
npm install 
```

## Backend configuration

- [ ] Press "Load" on Maven or head to Maven in IntelliJ and Reload all Maven Projects

# Running the Application 

### Starting the Backend Server

- [ ] Navigate to blackJack -> back-end -> src -> main -> java -> app -> BJServerApplication -> Press Run
- [ ] Ensure the server is running and no errors are provided, if the server doesn't launch you might not have installed the Prerequisites



### Starting the Frontend Server
- [ ] Navigate to blackJack -> front-end -> package.json 
- [ ] Run "serve"


# Troubleshooting
### Common Issues
 1. **Dependency Issues:**
    - Ensure all Prerequisites are installed.
    - If you are given an error when trying to run ``npm install`` it may help to change the ``vuetify`` version to ``2.6.0`` in ``package.json``
2. **Port Conflicts:** 
    - Ensure no other application is using port ``4909`` and ``8085``
