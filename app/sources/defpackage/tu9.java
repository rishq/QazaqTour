package defpackage;

import com.mapbox.bindgen.Value;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tu9 extends HashMap {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu9(Map map) {
        super(map);
        this.b = (byte) 3;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        switch (this.b) {
            case 1:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 2:
            default:
                return super.containsKey(obj);
            case 3:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsValue(Object obj) {
        switch (this.b) {
            case 1:
                if (obj == null ? true : obj instanceof String) {
                    return super.containsValue((String) obj);
                }
                return false;
            case 2:
            default:
                return super.containsValue(obj);
            case 3:
                if (obj instanceof Value) {
                    return super.containsValue((Value) obj);
                }
                return false;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object get(Object obj) {
        switch (this.b) {
            case 1:
                if (obj instanceof String) {
                    return (String) super.get((String) obj);
                }
                return null;
            case 2:
            default:
                return super.get(obj);
            case 3:
                if (obj instanceof String) {
                    return (Value) super.get((String) obj);
                }
                return null;
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.b) {
            case 1:
                return !(obj instanceof String) ? obj2 : (String) super.getOrDefault((String) obj, (String) obj2);
            case 2:
            default:
                return super.getOrDefault(obj, obj2);
            case 3:
                return !(obj instanceof String) ? obj2 : (Value) super.getOrDefault((String) obj, (Value) obj2);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.b) {
            case 1:
                if (!(obj instanceof String)) {
                    return false;
                }
                if (obj2 == null ? true : obj2 instanceof String) {
                    return super.remove((String) obj, (String) obj2);
                }
                return false;
            case 2:
            default:
                return super.remove(obj, obj2);
            case 3:
                if ((obj instanceof String) && (obj2 instanceof Value)) {
                    return super.remove((String) obj, (Value) obj2);
                }
                return false;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object remove(Object obj) {
        switch (this.b) {
            case 1:
                if (obj instanceof String) {
                    return (String) super.remove((String) obj);
                }
                return null;
            case 2:
            default:
                return super.remove(obj);
            case 3:
                if (obj instanceof String) {
                    return (Value) super.remove((String) obj);
                }
                return null;
        }
    }
}
