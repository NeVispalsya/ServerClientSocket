package com.hmCS;

import java.net.Socket;
import java.time.LocalDateTime;
import java.util.Objects;

public class ClientInfo {
    String name;
    Socket socket;
    LocalDateTime connectedAt;

    public ClientInfo(String name, Socket socket) {
        this.name = name;
        this.socket = socket;
        this.connectedAt = LocalDateTime.now();
    }

    public String getName() {
        return name;
    }

    public Socket getSocket() {
        return socket;
    }

    public LocalDateTime getConnectedAt() {
        return connectedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ClientInfo)) return false;
        ClientInfo that = (ClientInfo) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "ClientInfo{" +
                "name='" + name + '\'' +
                ", socket=" + socket +
                ", connectedAt=" + connectedAt +
                '}';
    }
}
