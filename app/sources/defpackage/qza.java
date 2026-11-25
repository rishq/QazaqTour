package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qza {
    public final e0a a;
    public final uu b;
    public final n1s c;
    public final pxa d;
    public ih3 e;
    public m5g f;
    public int g;
    public int h;
    public int i;
    public wwt j;

    public qza(e0a e0aVar, uu uuVar, n1s n1sVar, pxa pxaVar) {
        e0aVar.getClass();
        pxaVar.getClass();
        this.a = e0aVar;
        this.b = uuVar;
        this.c = n1sVar;
        this.d = pxaVar;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0274  */
    /* JADX WARN: Code duplicated, block: B:124:0x028d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0299  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02af  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:139:0x0311  */
    /* JADX WARN: Code duplicated, block: B:187:0x0312 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x02e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:74:0x0158  */
    public final q1s a(int i, int i2, int i3, boolean z, int i4, boolean z2) throws IOException {
        wwt wwtVar;
        ih3 ih3Var;
        m5g m5gVar;
        ArrayList arrayList;
        ih3 ih3Var2;
        uu uuVar;
        Proxy proxy;
        String hostAddress;
        int port;
        List<InetAddress> listC;
        boolean zContains;
        q1s q1sVar;
        uyt routeDatabase;
        Socket socketI;
        while (!this.c.q) {
            q1s q1sVar2 = this.c.k;
            if (q1sVar2 != null) {
                synchronized (q1sVar2) {
                    try {
                        if (!q1sVar2.j) {
                            n5g n5gVar = q1sVar2.b.a.i;
                            n5g n5gVar2 = this.b.i;
                            socketI = !(n5gVar.e == n5gVar2.e && Intrinsics.f(n5gVar.d, n5gVar2.d)) ? this.c.i() : null;
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.k == null) {
                    if (socketI != null) {
                        ua20.e(socketI);
                    }
                    this.d.connectionReleased(this.c, q1sVar2);
                    this.g = 0;
                    this.h = 0;
                    this.i = 0;
                    if (this.a.a(this.b, this.c, null, false)) {
                        q1sVar2 = this.c.k;
                        q1sVar2.getClass();
                        this.d.connectionAcquired(this.c, q1sVar2);
                    } else {
                        wwtVar = this.j;
                        try {
                            if (wwtVar != null) {
                                this.j = null;
                            } else {
                                ih3Var = this.e;
                                if (ih3Var == null && ih3Var.h()) {
                                    ih3 ih3Var3 = this.e;
                                    ih3Var3.getClass();
                                    if (!ih3Var3.h()) {
                                        ea20.f();
                                        return null;
                                    }
                                    ArrayList arrayList2 = (ArrayList) ih3Var3.c;
                                    int i5 = ih3Var3.b;
                                    ih3Var3.b = i5 + 1;
                                    wwtVar = (wwt) arrayList2.get(i5);
                                } else {
                                    m5gVar = this.f;
                                    if (m5gVar == null) {
                                        m5gVar = new m5g(this.b, this.c.b.getRouteDatabase(), this.c, this.d);
                                        this.f = m5gVar;
                                    }
                                    if (m5gVar.e()) {
                                        ea20.f();
                                        return null;
                                    }
                                    arrayList = new ArrayList();
                                    while (m5gVar.b < ((List) m5gVar.h).size()) {
                                        uuVar = (uu) m5gVar.d;
                                        if (m5gVar.b < ((List) m5gVar.h).size()) {
                                            throw new SocketException("No route to " + uuVar.i.d + "; exhausted proxy configurations: " + ((List) m5gVar.h));
                                        }
                                        List list = (List) m5gVar.h;
                                        int i6 = m5gVar.b;
                                        m5gVar.b = i6 + 1;
                                        proxy = (Proxy) list.get(i6);
                                        xv3 xv3Var = (xv3) m5gVar.f;
                                        pxa pxaVar = (pxa) m5gVar.g;
                                        ArrayList arrayList3 = new ArrayList();
                                        m5gVar.i = arrayList3;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            n5g n5gVar3 = uuVar.i;
                                            hostAddress = n5gVar3.d;
                                            port = n5gVar3.e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                bwm.s(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                                                return null;
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostAddress = inetSocketAddress.getHostName();
                                                hostAddress.getClass();
                                            } else {
                                                hostAddress = address.getHostAddress();
                                                hostAddress.getClass();
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostAddress + CoreConstants.COLON_CHAR + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList3.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                        } else {
                                            byte[] bArr = ua20.a;
                                            hostAddress.getClass();
                                            if (ua20.g.f(hostAddress)) {
                                                listC = a.c(InetAddress.getByName(hostAddress));
                                            } else {
                                                pxaVar.dnsStart(xv3Var, hostAddress);
                                                ((c56) uuVar.a).getClass();
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                                                    allByName.getClass();
                                                    List<InetAddress> listX = w52.X(allByName);
                                                    if (listX.isEmpty()) {
                                                        throw new UnknownHostException(uuVar.a + " returned no addresses for " + hostAddress);
                                                    }
                                                    pxaVar.dnsEnd(xv3Var, hostAddress, listX);
                                                    listC = listX;
                                                } catch (NullPointerException e) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                                                    unknownHostException.initCause(e);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator<InetAddress> it = listC.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(new InetSocketAddress(it.next(), port));
                                            }
                                        }
                                        Iterator it2 = m5gVar.i.iterator();
                                        while (it2.hasNext()) {
                                            wwt wwtVar2 = new wwt((uu) m5gVar.d, proxy, (InetSocketAddress) it2.next());
                                            uyt uytVar = (uyt) m5gVar.e;
                                            synchronized (uytVar) {
                                                zContains = uytVar.a.contains(wwtVar2);
                                            }
                                            if (zContains) {
                                                m5gVar.c.add(wwtVar2);
                                            } else {
                                                arrayList.add(wwtVar2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        oz4.w(arrayList, m5gVar.c);
                                        m5gVar.c.clear();
                                    }
                                    ih3Var2 = new ih3();
                                    ih3Var2.c = arrayList;
                                    this.e = ih3Var2;
                                    if (!this.c.q) {
                                        k530.n("Canceled");
                                        return null;
                                    }
                                    if (this.a.a(this.b, this.c, arrayList, false)) {
                                        q1sVar2 = this.c.k;
                                        q1sVar2.getClass();
                                        this.d.connectionAcquired(this.c, q1sVar2);
                                    } else {
                                        if (ih3Var2.h()) {
                                            ea20.f();
                                            return null;
                                        }
                                        int i7 = ih3Var2.b;
                                        ih3Var2.b = i7 + 1;
                                        wwtVar = (wwt) arrayList.get(i7);
                                        q1sVar = new q1s(this.a, wwtVar);
                                        this.c.s = q1sVar;
                                        q1sVar.c(i, i2, i3, i4, z, this.c, this.d);
                                        this.c.s = null;
                                        routeDatabase = this.c.b.getRouteDatabase();
                                        synchronized (routeDatabase) {
                                            routeDatabase.a.remove(wwtVar);
                                        }
                                        if (this.a.a(this.b, this.c, arrayList, true)) {
                                            q1s q1sVar3 = this.c.k;
                                            q1sVar3.getClass();
                                            this.j = wwtVar;
                                            Socket socket = q1sVar.d;
                                            socket.getClass();
                                            ua20.e(socket);
                                            this.d.connectionAcquired(this.c, q1sVar3);
                                            q1sVar2 = q1sVar3;
                                        } else {
                                            synchronized (q1sVar) {
                                                e0a e0aVar = this.a;
                                                e0aVar.getClass();
                                                byte[] bArr2 = ua20.a;
                                                ((ConcurrentLinkedQueue) e0aVar.e).add(q1sVar);
                                                ((ley) e0aVar.c).c((vh9) e0aVar.d, 0L);
                                                this.c.a(q1sVar);
                                                Unit unit2 = Unit.a;
                                            }
                                            this.d.connectionAcquired(this.c, q1sVar);
                                            q1sVar2 = q1sVar;
                                        }
                                    }
                                }
                            }
                            q1sVar.c(i, i2, i3, i4, z, this.c, this.d);
                            this.c.s = null;
                            routeDatabase = this.c.b.getRouteDatabase();
                            synchronized (routeDatabase) {
                                routeDatabase.a.remove(wwtVar);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    q1s q1sVar4 = this.c.k;
                                    q1sVar4.getClass();
                                    this.j = wwtVar;
                                    Socket socket2 = q1sVar.d;
                                    socket2.getClass();
                                    ua20.e(socket2);
                                    this.d.connectionAcquired(this.c, q1sVar4);
                                    q1sVar2 = q1sVar4;
                                } else {
                                    synchronized (q1sVar) {
                                        e0a e0aVar2 = this.a;
                                        e0aVar2.getClass();
                                        byte[] bArr3 = ua20.a;
                                        ((ConcurrentLinkedQueue) e0aVar2.e).add(q1sVar);
                                        ((ley) e0aVar2.c).c((vh9) e0aVar2.d, 0L);
                                        this.c.a(q1sVar);
                                        Unit unit3 = Unit.a;
                                        this.d.connectionAcquired(this.c, q1sVar);
                                        q1sVar2 = q1sVar;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            this.c.s = null;
                            throw th2;
                        }
                        arrayList = null;
                        q1sVar = new q1s(this.a, wwtVar);
                        this.c.s = q1sVar;
                    }
                } else if (socketI != null) {
                    k530.f("Check failed.");
                    return null;
                }
            } else {
                this.g = 0;
                this.h = 0;
                this.i = 0;
                if (this.a.a(this.b, this.c, null, false)) {
                    q1sVar2 = this.c.k;
                    q1sVar2.getClass();
                    this.d.connectionAcquired(this.c, q1sVar2);
                } else {
                    wwtVar = this.j;
                    if (wwtVar != null) {
                        this.j = null;
                    } else {
                        ih3Var = this.e;
                        if (ih3Var == null) {
                        }
                        m5gVar = this.f;
                        if (m5gVar == null) {
                            m5gVar = new m5g(this.b, this.c.b.getRouteDatabase(), this.c, this.d);
                            this.f = m5gVar;
                        }
                        if (m5gVar.e()) {
                            ea20.f();
                            return null;
                        }
                        arrayList = new ArrayList();
                        while (m5gVar.b < ((List) m5gVar.h).size()) {
                            uuVar = (uu) m5gVar.d;
                            if (m5gVar.b < ((List) m5gVar.h).size()) {
                                throw new SocketException("No route to " + uuVar.i.d + "; exhausted proxy configurations: " + ((List) m5gVar.h));
                            }
                            List list2 = (List) m5gVar.h;
                            int i8 = m5gVar.b;
                            m5gVar.b = i8 + 1;
                            proxy = (Proxy) list2.get(i8);
                            xv3 xv3Var2 = (xv3) m5gVar.f;
                            pxa pxaVar2 = (pxa) m5gVar.g;
                            ArrayList arrayList4 = new ArrayList();
                            m5gVar.i = arrayList4;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                n5g n5gVar4 = uuVar.i;
                                hostAddress = n5gVar4.d;
                                port = n5gVar4.e;
                            } else {
                                n5g n5gVar5 = uuVar.i;
                                hostAddress = n5gVar5.d;
                                port = n5gVar5.e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostAddress + CoreConstants.COLON_CHAR + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            oz4.w(arrayList, m5gVar.c);
                            m5gVar.c.clear();
                        }
                        ih3Var2 = new ih3();
                        ih3Var2.c = arrayList;
                        this.e = ih3Var2;
                        if (!this.c.q) {
                            k530.n("Canceled");
                            return null;
                        }
                        if (this.a.a(this.b, this.c, arrayList, false)) {
                            q1sVar2 = this.c.k;
                            q1sVar2.getClass();
                            this.d.connectionAcquired(this.c, q1sVar2);
                        } else {
                            if (ih3Var2.h()) {
                                ea20.f();
                                return null;
                            }
                            int i9 = ih3Var2.b;
                            ih3Var2.b = i9 + 1;
                            wwtVar = (wwt) arrayList.get(i9);
                            q1sVar = new q1s(this.a, wwtVar);
                            this.c.s = q1sVar;
                            q1sVar.c(i, i2, i3, i4, z, this.c, this.d);
                            this.c.s = null;
                            routeDatabase = this.c.b.getRouteDatabase();
                            synchronized (routeDatabase) {
                                routeDatabase.a.remove(wwtVar);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    q1s q1sVar5 = this.c.k;
                                    q1sVar5.getClass();
                                    this.j = wwtVar;
                                    Socket socket3 = q1sVar.d;
                                    socket3.getClass();
                                    ua20.e(socket3);
                                    this.d.connectionAcquired(this.c, q1sVar5);
                                    q1sVar2 = q1sVar5;
                                } else {
                                    synchronized (q1sVar) {
                                        e0a e0aVar3 = this.a;
                                        e0aVar3.getClass();
                                        byte[] bArr4 = ua20.a;
                                        ((ConcurrentLinkedQueue) e0aVar3.e).add(q1sVar);
                                        ((ley) e0aVar3.c).c((vh9) e0aVar3.d, 0L);
                                        this.c.a(q1sVar);
                                        Unit unit4 = Unit.a;
                                        this.d.connectionAcquired(this.c, q1sVar);
                                        q1sVar2 = q1sVar;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    q1sVar = new q1s(this.a, wwtVar);
                    this.c.s = q1sVar;
                    q1sVar.c(i, i2, i3, i4, z, this.c, this.d);
                    this.c.s = null;
                    routeDatabase = this.c.b.getRouteDatabase();
                    synchronized (routeDatabase) {
                        routeDatabase.a.remove(wwtVar);
                        if (this.a.a(this.b, this.c, arrayList, true)) {
                            q1s q1sVar6 = this.c.k;
                            q1sVar6.getClass();
                            this.j = wwtVar;
                            Socket socket4 = q1sVar.d;
                            socket4.getClass();
                            ua20.e(socket4);
                            this.d.connectionAcquired(this.c, q1sVar6);
                            q1sVar2 = q1sVar6;
                        } else {
                            synchronized (q1sVar) {
                                e0a e0aVar4 = this.a;
                                e0aVar4.getClass();
                                byte[] bArr5 = ua20.a;
                                ((ConcurrentLinkedQueue) e0aVar4.e).add(q1sVar);
                                ((ley) e0aVar4.c).c((vh9) e0aVar4.d, 0L);
                                this.c.a(q1sVar);
                                Unit unit5 = Unit.a;
                                this.d.connectionAcquired(this.c, q1sVar);
                                q1sVar2 = q1sVar;
                            }
                        }
                    }
                }
            }
            if (q1sVar2.i(z2)) {
                return q1sVar2;
            }
            q1sVar2.k();
            if (this.j == null) {
                ih3 ih3Var4 = this.e;
                if (ih3Var4 != null ? ih3Var4.h() : true) {
                    continue;
                } else {
                    m5g m5gVar2 = this.f;
                    if (!(m5gVar2 != null ? m5gVar2.e() : true)) {
                        k530.n("exhausted all routes");
                        return null;
                    }
                }
            }
        }
        k530.n("Canceled");
        return null;
    }

    public final void b(IOException iOException) {
        iOException.getClass();
        this.j = null;
        if ((iOException instanceof StreamResetException) && ((StreamResetException) iOException).b == eta.REFUSED_STREAM) {
            this.g++;
        } else if (iOException instanceof ConnectionShutdownException) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
