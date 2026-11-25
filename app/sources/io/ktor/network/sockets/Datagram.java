package io.ktor.network.sockets;

import defpackage.ssw;
import io.ktor.utils.io.core.ByteReadPacketKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/network/sockets/Datagram;", "", "Lssw;", "packet", "Lio/ktor/network/sockets/SocketAddress;", "address", "<init>", "(Lssw;Lio/ktor/network/sockets/SocketAddress;)V", "Lssw;", "getPacket", "()Lssw;", "Lio/ktor/network/sockets/SocketAddress;", "getAddress", "()Lio/ktor/network/sockets/SocketAddress;", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Datagram {
    private final SocketAddress address;
    private final ssw packet;

    public Datagram(ssw sswVar, SocketAddress socketAddress) {
        sswVar.getClass();
        socketAddress.getClass();
        this.packet = sswVar;
        this.address = socketAddress;
        if (ByteReadPacketKt.getRemaining(sswVar) <= 65535) {
            return;
        }
        throw new IllegalArgumentException(("Datagram size limit exceeded: " + ByteReadPacketKt.getRemaining(sswVar) + " of possible 65535").toString());
    }

    public final SocketAddress getAddress() {
        return this.address;
    }

    public final ssw getPacket() {
        return this.packet;
    }
}
