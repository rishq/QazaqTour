package io.netty.channel.socket.nio;

import defpackage.bwm;
import defpackage.ea20;
import io.ktor.network.sockets.SocketAddressJvmKt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class NioDomainSocketUtil {
    private static final Method GET_PATH_METHOD;
    private static final Method OF_METHOD;

    static {
        Method method;
        Method method2 = null;
        try {
            Class<?> cls = Class.forName(SocketAddressJvmKt.UNIX_DOMAIN_SOCKET_ADDRESS_CLASS);
            Method method3 = cls.getMethod("of", String.class);
            method = cls.getMethod("getPath", null);
            method2 = method3;
        } catch (Throwable unused) {
            method = null;
        }
        OF_METHOD = method2;
        GET_PATH_METHOD = method;
    }

    private NioDomainSocketUtil() {
    }

    public static void deleteSocketFile(SocketAddress socketAddress) {
        Method method = GET_PATH_METHOD;
        if (method == null) {
            ea20.q();
            return;
        }
        try {
            Path path = (Path) method.invoke(socketAddress, null);
            if (path != null) {
                path.toFile().delete();
            }
        } catch (IllegalAccessException e) {
            bwm.r(e);
        } catch (InvocationTargetException e2) {
            bwm.r(e2);
        }
    }

    public static SocketAddress newUnixDomainSocketAddress(String str) {
        Method method = OF_METHOD;
        if (method == null) {
            ea20.q();
            return null;
        }
        try {
            return (SocketAddress) method.invoke(null, str);
        } catch (IllegalAccessException e) {
            bwm.r(e);
            return null;
        } catch (InvocationTargetException e2) {
            bwm.r(e2);
            return null;
        }
    }
}
