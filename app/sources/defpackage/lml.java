package defpackage;

import android.content.SharedPreferences;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lml {
    public boolean a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;

    public lml(uj60 uj60Var, String str, boolean z) {
        this.e = uj60Var;
        cn1.u(str);
        this.d = str;
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    public mml a() {
        yol xolVar;
        Class<?> componentType;
        yol yolVar = (yol) this.d;
        if (yolVar == null) {
            Object obj = this.e;
            if (obj instanceof Integer) {
                xolVar = yol.b;
            } else if (obj instanceof int[]) {
                xolVar = yol.d;
            } else if (obj instanceof Long) {
                xolVar = yol.f;
            } else if (obj instanceof long[]) {
                xolVar = yol.g;
            } else if (obj instanceof Float) {
                xolVar = yol.i;
            } else if (obj instanceof float[]) {
                xolVar = yol.j;
            } else if (obj instanceof Boolean) {
                xolVar = yol.l;
            } else if (obj instanceof boolean[]) {
                xolVar = yol.m;
            } else {
                xolVar = ((obj instanceof String) || obj == null) ? yol.o : null;
            }
            if (xolVar != null) {
                yolVar = xolVar;
            } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                yolVar = yol.p;
            } else {
                obj.getClass();
                if (obj.getClass().isArray()) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    componentType2.getClass();
                    if (Parcelable.class.isAssignableFrom(componentType2)) {
                        Class<?> componentType3 = obj.getClass().getComponentType();
                        componentType3.getClass();
                        xolVar = new uol(componentType3);
                    } else if (obj.getClass().isArray()) {
                        componentType = obj.getClass().getComponentType();
                        componentType.getClass();
                        if (Serializable.class.isAssignableFrom(componentType)) {
                            Class<?> componentType4 = obj.getClass().getComponentType();
                            componentType4.getClass();
                            xolVar = new wol(componentType4);
                        } else if (obj instanceof Parcelable) {
                            xolVar = new vol(obj.getClass());
                        } else if (obj instanceof Enum) {
                            xolVar = new tol(obj.getClass());
                        } else {
                            if (obj instanceof Serializable) {
                                i1f.j("Object of type ", obj.getClass().getName(), " is not supported for navigation arguments.");
                                return null;
                            }
                            xolVar = new xol(obj.getClass());
                        }
                    } else if (obj instanceof Parcelable) {
                        xolVar = new vol(obj.getClass());
                    } else if (obj instanceof Enum) {
                        xolVar = new tol(obj.getClass());
                    } else {
                        if (obj instanceof Serializable) {
                            i1f.j("Object of type ", obj.getClass().getName(), " is not supported for navigation arguments.");
                            return null;
                        }
                        xolVar = new xol(obj.getClass());
                    }
                } else if (obj.getClass().isArray()) {
                    componentType = obj.getClass().getComponentType();
                    componentType.getClass();
                    if (Serializable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType5 = obj.getClass().getComponentType();
                        componentType5.getClass();
                        xolVar = new wol(componentType5);
                    } else if (obj instanceof Parcelable) {
                        xolVar = new vol(obj.getClass());
                    } else if (obj instanceof Enum) {
                        xolVar = new tol(obj.getClass());
                    } else {
                        if (obj instanceof Serializable) {
                            i1f.j("Object of type ", obj.getClass().getName(), " is not supported for navigation arguments.");
                            return null;
                        }
                        xolVar = new xol(obj.getClass());
                    }
                } else if (obj instanceof Parcelable) {
                    xolVar = new vol(obj.getClass());
                } else if (obj instanceof Enum) {
                    xolVar = new tol(obj.getClass());
                } else {
                    if (obj instanceof Serializable) {
                        i1f.j("Object of type ", obj.getClass().getName(), " is not supported for navigation arguments.");
                        return null;
                    }
                    xolVar = new xol(obj.getClass());
                }
                yolVar = xolVar;
            }
        }
        return new mml(yolVar, this.a, this.e, this.b, this.c);
    }

    public void b(Object obj) {
        this.e = obj;
        this.b = true;
    }

    public void c(boolean z) {
        SharedPreferences.Editor editorEdit = ((uj60) this.e).c2().edit();
        editorEdit.putBoolean((String) this.d, z);
        editorEdit.apply();
        this.c = z;
    }

    public boolean d() {
        if (!this.b) {
            this.b = true;
            this.c = ((uj60) this.e).c2().getBoolean((String) this.d, this.a);
        }
        return this.c;
    }
}
