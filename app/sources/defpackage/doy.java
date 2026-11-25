package defpackage;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.StylePropertyValue;
import io.ktor.http.ContentType;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class doy {
    public static final String a(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public static final void b(jy9 jy9Var, y3n y3nVar, nro nroVar, ckl cklVar) {
        jy9Var.getClass();
        y3nVar.getClass();
        nroVar.getClass();
        cklVar.getClass();
        String str = ((oro) nroVar).g.a.a;
        cklVar.b().getClass();
        str.getClass();
        if (jy9Var == jy9.A) {
            return;
        }
        y3nVar.getLocation();
    }

    public static int c(boolean z) {
        return z ? 0 : 8;
    }

    public static final Object d(StylePropertyValue stylePropertyValue) {
        rfx rfxVarU;
        stylePropertyValue.getClass();
        int i = u410.a[stylePropertyValue.getKind().ordinal()];
        if (i == 1) {
            Value value = stylePropertyValue.getValue();
            value.getClass();
            Serializable serializableE = e(value);
            if (String.class.isInstance(serializableE)) {
                return serializableE;
            }
            k530.o("Requested type String doesn't match ".concat(serializableE.getClass().getSimpleName()));
            return null;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    i1f.u("parsing ", stylePropertyValue.getKind(), " is not supported yet");
                    return null;
                }
                k530.l("Property is undefined");
                return null;
            }
            Value value2 = stylePropertyValue.getValue();
            value2.getClass();
            b5c b5cVarF = f(value2);
            if (String.class.isInstance(b5cVarF)) {
                return b5cVarF;
            }
            k530.l("Requested type String doesn't match ".concat(b5c.class.getSimpleName()));
            return null;
        }
        Value value3 = stylePropertyValue.getValue();
        value3.getClass();
        Object contents = value3.getContents();
        if (contents instanceof HashMap) {
            phm phmVar = new phm((byte) 25);
            HashMap map = (HashMap) contents;
            Value value4 = (Value) map.get("delay");
            if (value4 != null) {
                Object contents2 = value4.getContents();
                contents2.getClass();
                phmVar.z(((Long) contents2).longValue());
            }
            Value value5 = (Value) map.get("duration");
            if (value5 != null) {
                Object contents3 = value5.getContents();
                contents3.getClass();
                phmVar.A(((Long) contents3).longValue());
            }
            rfxVarU = phmVar.u();
        } else {
            if (!(contents instanceof List)) {
                qfu.k(value3, "unable to unwrap to StyleTransition: ");
                return null;
            }
            List list = (List) contents;
            phm phmVar2 = new phm((byte) 25);
            Object contents4 = ((Value) list.get(0)).getContents();
            contents4.getClass();
            phmVar2.A(((Long) contents4).longValue());
            Object contents5 = ((Value) list.get(1)).getContents();
            contents5.getClass();
            phmVar2.z(((Long) contents5).longValue());
            rfxVarU = phmVar2.u();
        }
        if (String.class.isInstance(rfxVarU)) {
            return rfxVarU;
        }
        k530.l("Requested type String doesn't match ".concat(rfx.class.getSimpleName()));
        return null;
    }

    public static final Serializable e(Value value) {
        value.getClass();
        Object contents = value.getContents();
        if (contents instanceof Double) {
            return (Serializable) contents;
        }
        if (contents instanceof Long) {
            return (Serializable) contents;
        }
        if (contents instanceof Boolean) {
            return (Serializable) contents;
        }
        if (contents instanceof String) {
            return (Serializable) contents;
        }
        if (contents instanceof double[]) {
            return (Serializable) contents;
        }
        if (contents instanceof long[]) {
            return (Serializable) contents;
        }
        if (contents instanceof boolean[]) {
            return (Serializable) contents;
        }
        if (contents instanceof List) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) contents).iterator();
            while (it.hasNext()) {
                arrayList.add(e((Value) it.next()));
            }
            return arrayList;
        }
        if (!(contents instanceof HashMap)) {
            StringBuilder sb = new StringBuilder("unable to unwrap Value of content type: ");
            Object contents2 = value.getContents();
            sb.append(contents2 != null ? contents2.getClass().getSimpleName() : null);
            throw new UnsupportedOperationException(sb.toString());
        }
        HashMap map = (HashMap) contents;
        HashMap map2 = new HashMap();
        Set<String> setKeySet = map.keySet();
        setKeySet.getClass();
        for (String str : setKeySet) {
            Value value2 = (Value) map.get(str);
            if (value2 != null) {
                str.getClass();
                map2.put(str, e(value2));
            }
        }
        return map2;
    }

    public static final b5c f(Value value) {
        value.getClass();
        Object contents = value.getContents();
        if (contents instanceof Double) {
            return new b5c(((Number) contents).doubleValue());
        }
        if (contents instanceof Long) {
            return new b5c(((Number) contents).longValue());
        }
        if (contents instanceof Boolean) {
            Boolean bool = (Boolean) contents;
            b5c b5cVar = new b5c(bool.booleanValue());
            b5cVar.a = bool;
            return b5cVar;
        }
        if (contents instanceof String) {
            return new b5c((String) contents);
        }
        if (!(contents instanceof List)) {
            if (!(contents instanceof HashMap)) {
                qfu.k(value, "unable to unwrap to Expression: ");
                return null;
            }
            HashMap map = (HashMap) contents;
            b5c b5cVar2 = new b5c((HashMap<String, Value>) map);
            b5cVar2.a = map;
            return b5cVar2;
        }
        List list = (List) contents;
        Object contents2 = ((Value) CollectionsKt.U(list)).getContents();
        String str = contents2 instanceof String ? (String) contents2 : null;
        if (str == null) {
            return new b5c(list);
        }
        if ("literal".equals(str)) {
            Object contents3 = ((Value) CollectionsKt.d0(list)).getContents();
            if (contents3 instanceof List) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) contents3).iterator();
                while (it.hasNext()) {
                    arrayList.add(f((Value) it.next()));
                }
                y4c y4cVar = new y4c("literal");
                y4cVar.b.add(new b5c(arrayList));
                return y4cVar.c();
            }
            if (contents3 instanceof HashMap) {
                HashMap map2 = new HashMap();
                for (Map.Entry entry : ((HashMap) contents3).entrySet()) {
                    map2.put((String) entry.getKey(), f((Value) entry.getValue()));
                }
                HashMap map3 = new HashMap();
                for (Map.Entry entry2 : map2.entrySet()) {
                    map3.put((String) entry2.getKey(), uny.e(entry2.getValue()));
                }
                y4c y4cVar2 = new y4c("literal");
                b5c b5cVar3 = new b5c((HashMap<String, Value>) map3);
                b5cVar3.a = map3;
                y4cVar2.b.add(b5cVar3);
                return y4cVar2.c();
            }
        } else if (ContentType.Image.TYPE.equals(str)) {
            z4c z4cVar = new z4c();
            Iterator it2 = CollectionsKt.Q(1, list).iterator();
            while (it2.hasNext()) {
                z4cVar.b.add(f((Value) it2.next()));
            }
            return z4cVar.c();
        }
        List listQ = CollectionsKt.Q(1, list);
        y4c y4cVar3 = new y4c(str);
        Iterator it3 = listQ.iterator();
        while (it3.hasNext()) {
            y4cVar3.b.add(f((Value) it3.next()));
        }
        return y4cVar3.c();
    }

    public static int g(int i) {
        int[] iArr = {1, 2, 3};
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }
}
