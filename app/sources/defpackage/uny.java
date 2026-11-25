package defpackage;

import com.google.gson.JsonPrimitive;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.TileCacheBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class uny {
    public static final long a(int i, int i2) {
        if (i < 0 || i2 < 0) {
            hmg.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + ']');
        }
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = tny.c;
        return j;
    }

    public static void b(String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(str);
    }

    public static final long c(int i, long j) {
        int i2 = tny.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : a(i4, i);
    }

    public static final fo20 d(f9k f9kVar) {
        d9k plugin = f9kVar.getPlugin("MAPBOX_VIEWPORT_PLUGIN_ID");
        plugin.getClass();
        return (fo20) plugin;
    }

    public static Value e(Object obj) {
        obj.getClass();
        if (obj instanceof Value) {
            return (Value) obj;
        }
        if (obj instanceof b5c) {
            return (Value) obj;
        }
        if (obj instanceof rfx) {
            rfx rfxVar = (rfx) obj;
            HashMap map = new HashMap();
            map.put("delay", new Value(0L));
            map.put("duration", new Value(0L));
            Long l = rfxVar.b;
            if (l != null) {
                map.put("delay", new Value(l.longValue()));
            }
            Long l2 = rfxVar.a;
            if (l2 != null) {
                map.put("duration", new Value(l2.longValue()));
            }
            return new Value((HashMap<String, Value>) map);
        }
        if (obj instanceof uth) {
            return new Value(((uth) obj).getValue());
        }
        if (obj instanceof TileCacheBudget) {
            TileCacheBudget tileCacheBudget = (TileCacheBudget) obj;
            HashMap map2 = new HashMap();
            TileCacheBudget.Type typeInfo = tileCacheBudget.getTypeInfo();
            int i = typeInfo == null ? -1 : otw.a[typeInfo.ordinal()];
            if (i == 1) {
                map2.put("megabytes", new Value(tileCacheBudget.getTileCacheBudgetInMegabytes().getSize()));
            } else {
                if (i != 2) {
                    throw new MapboxStyleException("Failed to parse TileCacheBudget: " + tileCacheBudget);
                }
                map2.put("tiles", new Value(tileCacheBudget.getTileCacheBudgetInTiles().getSize()));
            }
            return new Value((HashMap<String, Value>) map2);
        }
        if (obj instanceof Integer) {
            return new Value(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            return new Value((String) obj);
        }
        if (obj instanceof Boolean) {
            return new Value(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            double dDoubleValue = number.doubleValue();
            if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue)) {
                return new Value(number.doubleValue());
            }
            k530.l("Value can not be Double.NaN, Double.POSITIVE_INFINITY or Double.NEGATIVE_INFINITY");
            return null;
        }
        if (obj instanceof Float) {
            Number number2 = (Number) obj;
            float fFloatValue = number2.floatValue();
            if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue)) {
                return new Value(number2.floatValue());
            }
            k530.l("Value can not be Float.NaN, Float.POSITIVE_INFINITY or Float.NEGATIVE_INFINITY");
            return null;
        }
        if (obj instanceof Long) {
            return new Value(((Number) obj).longValue());
        }
        int i2 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            ArrayList arrayList = new ArrayList(iArr.length);
            int length = iArr.length;
            while (i2 < length) {
                arrayList.add(e(Long.valueOf(iArr[i2])));
                i2++;
            }
            return new Value((List<Value>) arrayList);
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            ArrayList arrayList2 = new ArrayList(zArr.length);
            int length2 = zArr.length;
            while (i2 < length2) {
                arrayList2.add(e(Boolean.valueOf(zArr[i2])));
                i2++;
            }
            return new Value((List<Value>) arrayList2);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            ArrayList arrayList3 = new ArrayList(dArr.length);
            int length3 = dArr.length;
            while (i2 < length3) {
                arrayList3.add(e(Double.valueOf(dArr[i2])));
                i2++;
            }
            return new Value((List<Value>) arrayList3);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            ArrayList arrayList4 = new ArrayList(fArr.length);
            int length4 = fArr.length;
            while (i2 < length4) {
                arrayList4.add(e(Double.valueOf(fArr[i2])));
                i2++;
            }
            return new Value((List<Value>) arrayList4);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            ArrayList arrayList5 = new ArrayList(jArr.length);
            int length5 = jArr.length;
            while (i2 < length5) {
                arrayList5.add(e(Long.valueOf(jArr[i2])));
                i2++;
            }
            return new Value((List<Value>) arrayList5);
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            ArrayList arrayList6 = new ArrayList(objArr.length);
            int length6 = objArr.length;
            while (i2 < length6) {
                Object obj2 = objArr[i2];
                arrayList6.add(obj2 != null ? e(obj2) : null);
                i2++;
            }
            return new Value((List<Value>) arrayList6);
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList7 = new ArrayList(jz4.q(10, iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                arrayList7.add(next != null ? e(next) : null);
            }
            return new Value((List<Value>) arrayList7);
        }
        if (obj instanceof HashMap) {
            HashMap map3 = new HashMap();
            HashMap map4 = (HashMap) obj;
            Set<String> setKeySet = map4.keySet();
            setKeySet.getClass();
            for (String str : setKeySet) {
                str.getClass();
                Object obj3 = map4.get(str);
                obj3.getClass();
                map3.put(str, e(obj3));
            }
            return new Value((HashMap<String, Value>) map3);
        }
        if (!(obj instanceof JsonPrimitive)) {
            i1f.u("Wrapping \"", obj.getClass().getSimpleName(), "\" is not supported.");
            return null;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
        if (jsonPrimitive.isBoolean()) {
            return new Value(jsonPrimitive.getAsBoolean());
        }
        if (jsonPrimitive.isNumber()) {
            return new Value(jsonPrimitive.getAsDouble());
        }
        if (jsonPrimitive.isString()) {
            return new Value(jsonPrimitive.getAsString());
        }
        k530.l(rr4.j(obj, "Failed to parse JsonPrimitive: "));
        return null;
    }

    public static int f(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
