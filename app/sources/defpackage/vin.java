package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vin implements v0s {
    private Object value;

    public vin(Object obj) {
        this.value = obj;
    }

    public void afterChange(dgh dghVar, Object obj, Object obj2) {
        dghVar.getClass();
    }

    public boolean beforeChange(dgh dghVar, Object obj, Object obj2) {
        dghVar.getClass();
        return true;
    }

    @Override // defpackage.p0s
    public Object getValue(Object obj, dgh dghVar) {
        dghVar.getClass();
        return this.value;
    }

    @Override // defpackage.v0s
    public void setValue(Object obj, dgh dghVar, Object obj2) {
        dghVar.getClass();
        Object obj3 = this.value;
        if (beforeChange(dghVar, obj3, obj2)) {
            this.value = obj2;
            afterChange(dghVar, obj3, obj2);
        }
    }

    public String toString() {
        return coi.k(new StringBuilder("ObservableProperty(value="), this.value, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
