package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p720 {
    private HashMap<Integer, o720> mapStatsByMonth = new HashMap<>();
    private x620 totals;

    public final HashMap<Integer, o720> getMapStatsByMonth() {
        return this.mapStatsByMonth;
    }

    public final x620 getTotals() {
        return this.totals;
    }

    public final void setMapStatsByMonth(HashMap<Integer, o720> map) {
        map.getClass();
        this.mapStatsByMonth = map;
    }

    public final void setTotals(x620 x620Var) {
        this.totals = x620Var;
    }
}
