# Use an official Eclipse Temurin runtime as a parent image
FROM eclipse-temurin:17-jdk

# Set the working directory in the container
WORKDIR /app

# Copy the current directory contents into the container at /app
COPY . /app

# Compile the Java application
RUN javac Main.java

# Make port 8081 available to the world outside this container
EXPOSE 8081

# Run the application (compile first to support volume mounts)
CMD ["sh", "-c", "javac Main.java && java Main"]
