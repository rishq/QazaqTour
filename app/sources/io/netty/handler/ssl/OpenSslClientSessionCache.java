package io.netty.handler.ssl;

import ch.qos.logback.core.CoreConstants;
import defpackage.rr4;
import io.netty.internal.tcnative.SSL;
import io.netty.util.AsciiString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
final class OpenSslClientSessionCache extends OpenSslSessionCache {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Map<HostPort, Set<OpenSslSessionCache.NativeSslSession>> sessions;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class HostPort {
        private final int hash;
        private final String host;
        private final int port;

        public HostPort(String str, int i) {
            this.host = str;
            this.port = i;
            this.hash = (AsciiString.hashCode(str) * 31) + i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof HostPort)) {
                return false;
            }
            HostPort hostPort = (HostPort) obj;
            return this.port == hostPort.port && this.host.equalsIgnoreCase(hostPort.host);
        }

        public int hashCode() {
            return this.hash;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("HostPort{host='");
            sb.append(this.host);
            sb.append("', port=");
            return rr4.p(sb, this.port, CoreConstants.CURLY_RIGHT);
        }
    }

    public OpenSslClientSessionCache(OpenSslEngineMap openSslEngineMap) {
        super(openSslEngineMap);
        this.sessions = new HashMap();
    }

    private static HostPort keyFor(String str, int i) {
        if (str != null || i >= 1) {
            return new HostPort(str, i);
        }
        return null;
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public synchronized void clear() {
        super.clear();
        this.sessions.clear();
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public boolean sessionCreated(OpenSslSessionCache.NativeSslSession nativeSslSession) {
        HostPort hostPortKeyFor = keyFor(nativeSslSession.getPeerHost(), nativeSslSession.getPeerPort());
        if (hostPortKeyFor == null) {
            return false;
        }
        Set<OpenSslSessionCache.NativeSslSession> hashSet = this.sessions.get(hostPortKeyFor);
        if (hashSet == null) {
            hashSet = new HashSet<>(4);
            this.sessions.put(hostPortKeyFor, hashSet);
        }
        hashSet.add(nativeSslSession);
        return true;
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public void sessionRemoved(OpenSslSessionCache.NativeSslSession nativeSslSession) {
        Set<OpenSslSessionCache.NativeSslSession> set;
        HostPort hostPortKeyFor = keyFor(nativeSslSession.getPeerHost(), nativeSslSession.getPeerPort());
        if (hostPortKeyFor == null || (set = this.sessions.get(hostPortKeyFor)) == null) {
            return;
        }
        set.remove(nativeSslSession);
        if (set.isEmpty()) {
            this.sessions.remove(hostPortKeyFor);
        }
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public boolean setSession(long j, OpenSslInternalSession openSslInternalSession, String str, int i) {
        HostPort hostPortKeyFor = keyFor(str, i);
        if (hostPortKeyFor == null) {
            return false;
        }
        synchronized (this) {
            try {
                Set<OpenSslSessionCache.NativeSslSession> set = this.sessions.get(hostPortKeyFor);
                if (set == null) {
                    return false;
                }
                if (set.isEmpty()) {
                    this.sessions.remove(hostPortKeyFor);
                    return false;
                }
                OpenSslSessionCache.NativeSslSession nativeSslSession = null;
                ArrayList arrayList = null;
                for (OpenSslSessionCache.NativeSslSession nativeSslSession2 : set) {
                    if (nativeSslSession2.isValid()) {
                        nativeSslSession = nativeSslSession2;
                        break;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                    }
                    arrayList.add(nativeSslSession2);
                }
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        removeSessionWithId(((OpenSslSessionCache.NativeSslSession) it.next()).sessionId());
                    }
                }
                if (nativeSslSession == null) {
                    return false;
                }
                boolean session = SSL.setSession(j, nativeSslSession.session());
                boolean zShouldBeSingleUse = session ? nativeSslSession.shouldBeSingleUse() : false;
                if (session) {
                    if (zShouldBeSingleUse) {
                        nativeSslSession.invalidate();
                        openSslInternalSession.invalidate();
                    }
                    nativeSslSession.setLastAccessedTime(System.currentTimeMillis());
                    openSslInternalSession.setSessionDetails(nativeSslSession.getCreationTime(), nativeSslSession.getLastAccessedTime(), nativeSslSession.sessionId(), nativeSslSession.keyValueStorage);
                }
                return session;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
