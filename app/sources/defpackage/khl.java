package defpackage;

import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class khl extends jhl {
    public khl(Class cls, String str, String str2, int i) {
        super(hw3.NO_RECEIVER, cls, str, str2, i);
    }

    public Object get(Object obj) {
        return ((eos) getGetter()).call(obj);
    }

    public void set(Object obj, Object obj2) throws IllegalCallableAccessException {
        ((eos) getSetter()).call(obj, obj2);
    }
}
