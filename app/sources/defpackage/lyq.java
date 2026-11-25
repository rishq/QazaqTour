package defpackage;

import ch.qos.logback.core.pattern.parser.Parser;
import com.mapbox.common.HttpHeaders;
import io.netty.handler.codec.http.HttpConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class lyq {
    public static final c7h a = new c7h(uen.NULLABLE, false);
    public static final c7h b;
    public static final c7h c;
    public static final LinkedHashMap d;

    static {
        boolean z = false;
        uen uenVar = uen.NOT_NULL;
        b = new c7h(uenVar, false);
        c = new c7h(uenVar, true);
        x5b x5bVar = new x5b((byte) 2);
        byte b2 = 20;
        new phm(x5bVar, "java/util/Iterator", z, b2).G("forEachRemaining", null, new iyq("java/util/function/Consumer", (byte) 0));
        new phm(x5bVar, "java/lang/Iterable", z, b2).G("spliterator", null, new x79((byte) 4));
        phm phmVar = new phm(x5bVar, "java/util/Collection", z, b2);
        phmVar.G("removeIf", null, new iyq("java/util/function/Predicate", (byte) 17));
        phmVar.G("stream", null, new iyq("java/util/stream/Stream", (byte) 26));
        phmVar.G("parallelStream", null, new kyq("java/util/stream/Stream", (byte) 1));
        phm phmVar2 = new phm(x5bVar, "java/util/List", z, b2);
        phmVar2.G("replaceAll", null, new kyq("java/util/function/UnaryOperator", (byte) 2));
        phmVar2.G("addFirst", "2.1", new kyq("java/lang/Object", (byte) 3));
        phmVar2.G("addLast", "2.1", new kyq("java/lang/Object", (byte) 4));
        phmVar2.G("removeFirst", "2.1", new kyq("java/lang/Object", (byte) 5));
        phmVar2.G("removeLast", "2.1", new kyq("java/lang/Object", (byte) 6));
        phm phmVar3 = new phm(x5bVar, "java/util/LinkedList", z, b2);
        phmVar3.G("addFirst", "2.1", new iyq("java/lang/Object", (byte) 1));
        phmVar3.G("addLast", "2.1", new iyq("java/lang/Object", (byte) 2));
        phmVar3.G("removeFirst", "2.1", new iyq("java/lang/Object", (byte) 3));
        phmVar3.G("removeLast", "2.1", new iyq("java/lang/Object", (byte) 4));
        phm phmVar4 = new phm(x5bVar, "java/util/LinkedHashSet", z, b2);
        phmVar4.G("addFirst", "2.2", new iyq("java/lang/Object", (byte) 5));
        phmVar4.G("addLast", "2.2", new iyq("java/lang/Object", (byte) 6));
        phmVar4.G("removeFirst", "2.2", new iyq("java/lang/Object", (byte) 7));
        phmVar4.G("removeLast", "2.2", new iyq("java/lang/Object", (byte) 8));
        phmVar4.G("getFirst", "2.2", new iyq("java/lang/Object", (byte) 9));
        phmVar4.G("getLast", "2.2", new iyq("java/lang/Object", (byte) 10));
        phm phmVar5 = new phm(x5bVar, "java/util/Map", z, b2);
        phmVar5.G("forEach", null, new iyq("java/util/function/BiConsumer", (byte) 11));
        phmVar5.G("putIfAbsent", null, new iyq("java/lang/Object", (byte) 12));
        phmVar5.G(Parser.REPLACE_CONVERTER_WORD, null, new iyq("java/lang/Object", HttpConstants.CR));
        phmVar5.G(Parser.REPLACE_CONVERTER_WORD, null, new iyq("java/lang/Object", (byte) 14));
        phmVar5.G("replaceAll", null, new iyq("java/util/function/BiFunction", (byte) 15));
        phmVar5.G("compute", null, new jyq("java/lang/Object", "java/util/function/BiFunction", (byte) 0));
        phmVar5.G("computeIfAbsent", null, new jyq("java/lang/Object", "java/util/function/Function", (byte) 1));
        phmVar5.G("computeIfPresent", null, new jyq("java/lang/Object", "java/util/function/BiFunction", (byte) 2));
        phmVar5.G("merge", null, new jyq("java/lang/Object", "java/util/function/BiFunction", (byte) 3));
        phm phmVar6 = new phm(x5bVar, "java/util/LinkedHashMap", z, b2);
        phmVar6.G("putFirst", "2.2", new iyq("java/lang/Object", (byte) 16));
        phmVar6.G("putLast", "2.2", new iyq("java/lang/Object", (byte) 18));
        phm phmVar7 = new phm(x5bVar, "java/util/Optional", z, b2);
        phmVar7.G("empty", null, new iyq("java/util/Optional", (byte) 19));
        phmVar7.G("of", null, new jyq("java/lang/Object", "java/util/Optional", (byte) 4));
        phmVar7.G("ofNullable", null, new jyq("java/lang/Object", "java/util/Optional", (byte) 5));
        phmVar7.G("get", null, new iyq("java/lang/Object", (byte) 20));
        phmVar7.G("ifPresent", null, new iyq("java/util/function/Consumer", (byte) 21));
        new phm(x5bVar, "java/lang/ref/Reference", z, b2).G("get", null, new iyq("java/lang/Object", (byte) 22));
        new phm(x5bVar, "java/util/function/Predicate", z, b2).G("test", null, new iyq("java/lang/Object", (byte) 23));
        new phm(x5bVar, "java/util/function/BiPredicate", z, b2).G("test", null, new iyq("java/lang/Object", (byte) 24));
        new phm(x5bVar, "java/util/function/Consumer", z, b2).G(HttpHeaders.ACCEPT, null, new iyq("java/lang/Object", (byte) 25));
        new phm(x5bVar, "java/util/function/BiConsumer", z, b2).G(HttpHeaders.ACCEPT, null, new iyq("java/lang/Object", (byte) 27));
        new phm(x5bVar, "java/util/function/Function", z, b2).G("apply", null, new iyq("java/lang/Object", (byte) 28));
        new phm(x5bVar, "java/util/function/BiFunction", z, b2).G("apply", null, new iyq("java/lang/Object", (byte) 29));
        new phm(x5bVar, "java/util/function/Supplier", z, b2).G("get", null, new kyq("java/lang/Object", (byte) 0));
        d = x5bVar.a;
    }

    public static final LinkedHashMap a() {
        return d;
    }
}
