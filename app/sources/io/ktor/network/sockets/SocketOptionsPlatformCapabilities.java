package io.ktor.network.sockets;

import com.appsflyer.AppsFlyerProperties;
import defpackage.aaa;
import defpackage.d6e;
import defpackage.jz4;
import defpackage.k530;
import defpackage.rjk;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.SocketOption;
import java.nio.channels.DatagramChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lio/ktor/network/sockets/SocketOptionsPlatformCapabilities;", "", "<init>", "()V", "Ljava/nio/channels/SocketChannel;", AppsFlyerProperties.CHANNEL, "", "setReusePort", "(Ljava/nio/channels/SocketChannel;)V", "Ljava/nio/channels/ServerSocketChannel;", "(Ljava/nio/channels/ServerSocketChannel;)V", "Ljava/nio/channels/DatagramChannel;", "(Ljava/nio/channels/DatagramChannel;)V", "", "name", "socketOption", "(Ljava/lang/String;)Ljava/lang/Object;", "", "Ljava/lang/reflect/Field;", "standardSocketOptions", "Ljava/util/Map;", "Ljava/lang/reflect/Method;", "channelSetOption", "Ljava/lang/reflect/Method;", "serverChannelSetOption", "datagramSetOption", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocketOptionsPlatformCapabilities {
    public static final SocketOptionsPlatformCapabilities INSTANCE = new SocketOptionsPlatformCapabilities();
    private static final Method channelSetOption;
    private static final Method datagramSetOption;
    private static final Method serverChannelSetOption;
    private static final Map<String, Field> standardSocketOptions;

    static {
        Map linkedHashMap;
        Method method;
        Method method2;
        Class<?> cls;
        Method[] methods;
        int length;
        int i;
        try {
            Field[] fields = Class.forName("java.net.StandardSocketOptions").getFields();
            if (fields != null) {
                ArrayList arrayList = new ArrayList();
                for (Field field : fields) {
                    int modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && Modifier.isPublic(modifiers)) {
                        arrayList.add(field);
                    }
                }
                int iA = rjk.a(jz4.q(10, arrayList));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap = new LinkedHashMap(iA);
                for (Object obj : arrayList) {
                    String name = ((Field) obj).getName();
                    name.getClass();
                    linkedHashMap.put(name, obj);
                }
            } else {
                linkedHashMap = aaa.b;
                linkedHashMap.getClass();
            }
        } catch (Throwable unused) {
            linkedHashMap = aaa.b;
            linkedHashMap.getClass();
        }
        standardSocketOptions = linkedHashMap;
        Method method3 = null;
        try {
            try {
                Class<?> cls2 = Class.forName("java.nio.channels.SocketChannel");
                Method[] methods2 = cls2.getMethods();
                methods2.getClass();
                int length2 = methods2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        method = null;
                        break;
                    }
                    method = methods2[i2];
                    int modifiers2 = method.getModifiers();
                    if (Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2) && Intrinsics.f(method.getName(), "setOption") && method.getParameterTypes().length == 2 && Intrinsics.f(method.getReturnType(), cls2) && Intrinsics.f(method.getParameterTypes()[0], SocketOption.class) && Intrinsics.f(method.getParameterTypes()[1], Object.class)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                while (true) {
                    if (i >= length) {
                        method2 = null;
                        break;
                    }
                    method2 = methods[i];
                    int modifiers3 = method2.getModifiers();
                    if (Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3) && Intrinsics.f(method2.getName(), "setOption") && method2.getParameterTypes().length == 2 && Intrinsics.f(method2.getReturnType(), cls) && Intrinsics.f(method2.getParameterTypes()[0], SocketOption.class) && Intrinsics.f(method2.getParameterTypes()[1], Object.class)) {
                        break;
                    } else {
                        i++;
                    }
                }
            } catch (Throwable unused2) {
            }
            cls = Class.forName("java.nio.channels.ServerSocketChannel");
            methods = cls.getMethods();
            methods.getClass();
            length = methods.length;
            i = 0;
        } catch (Throwable unused3) {
        }
        channelSetOption = method;
        serverChannelSetOption = method2;
        try {
            Class<?> cls3 = Class.forName("java.nio.channels.DatagramChannel");
            Method[] methods3 = cls3.getMethods();
            methods3.getClass();
            for (Method method4 : methods3) {
                int modifiers4 = method4.getModifiers();
                if (Modifier.isPublic(modifiers4) && !Modifier.isStatic(modifiers4) && Intrinsics.f(method4.getName(), "setOption") && method4.getParameterTypes().length == 2 && Intrinsics.f(method4.getReturnType(), cls3) && Intrinsics.f(method4.getParameterTypes()[0], SocketOption.class) && Intrinsics.f(method4.getParameterTypes()[1], Object.class)) {
                    method3 = method4;
                    break;
                }
            }
        } catch (Throwable unused4) {
        }
        datagramSetOption = method3;
    }

    private SocketOptionsPlatformCapabilities() {
    }

    private final Object socketOption(String name) throws IOException {
        Object obj;
        Field field = standardSocketOptions.get(name);
        if (field != null && (obj = field.get(null)) != null) {
            return obj;
        }
        k530.n(d6e.B("Socket option ", name, " is not supported"));
        return null;
    }

    public final void setReusePort(SocketChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        channel.getClass();
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = channelSetOption;
        method.getClass();
        method.invoke(channel, objSocketOption, Boolean.TRUE);
    }

    public final void setReusePort(ServerSocketChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        channel.getClass();
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = serverChannelSetOption;
        method.getClass();
        method.invoke(channel, objSocketOption, Boolean.TRUE);
    }

    public final void setReusePort(DatagramChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        channel.getClass();
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = datagramSetOption;
        method.getClass();
        method.invoke(channel, objSocketOption, Boolean.TRUE);
    }
}
