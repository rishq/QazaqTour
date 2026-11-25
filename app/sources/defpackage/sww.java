package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class sww {
    public static final sww FALSE;
    public static final sww INDEX;
    public static final sww MAP_GET_OR_DEFAULT;
    public static final sww NULL;
    public static final /* synthetic */ sww[] c;
    public final Object b;

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        sww swwVar = new sww(0, ActionConst.NULL, null);
        NULL = swwVar;
        sww swwVar2 = new sww(1, "INDEX", -1);
        INDEX = swwVar2;
        sww swwVar3 = new sww(2, "FALSE", Boolean.FALSE);
        FALSE = swwVar3;
        rww rwwVar = new rww("MAP_GET_OR_DEFAULT", 3, defaultConstructorMarker, defaultConstructorMarker);
        MAP_GET_OR_DEFAULT = rwwVar;
        c = new sww[]{swwVar, swwVar2, swwVar3, rwwVar};
    }

    public sww(int i, String str, Object obj) {
        super(str, i);
        this.b = obj;
    }

    public static sww valueOf(String str) {
        return (sww) Enum.valueOf(sww.class, str);
    }

    public static sww[] values() {
        return (sww[]) c.clone();
    }

    public /* synthetic */ sww(String str, int i, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, obj);
    }
}
