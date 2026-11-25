package ch.qos.logback.core.recovery;

import ch.qos.logback.core.net.SyslogOutputStream;
import defpackage.d6e;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.OutputStream;
import java.net.SocketException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes2.dex */
public class ResilientSyslogOutputStream extends ResilientOutputStreamBase {
    int port;
    String syslogHost;

    public ResilientSyslogOutputStream(String str, int i) throws SocketException, UnknownHostException {
        this.syslogHost = str;
        this.port = i;
        this.os = new SyslogOutputStream(str, i);
        this.presumedClean = true;
    }

    @Override // ch.qos.logback.core.recovery.ResilientOutputStreamBase
    public String getDescription() {
        StringBuilder sb = new StringBuilder("syslog [");
        sb.append(this.syslogHost);
        sb.append(ServerSentEventKt.COLON);
        return d6e.q(sb, "]", this.port);
    }

    @Override // ch.qos.logback.core.recovery.ResilientOutputStreamBase
    public OutputStream openNewOutputStream() throws IOException {
        return new SyslogOutputStream(this.syslogHost, this.port);
    }

    public String toString() {
        return "c.q.l.c.recovery.ResilientSyslogOutputStream@" + System.identityHashCode(this);
    }
}
