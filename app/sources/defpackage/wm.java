package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wm {
    public static final guq a = new guq(iz4.j(fg9.REFERENCE_INDEX, fg9.ELEVATION), iz4.j(Double.valueOf(100.0d), Double.valueOf(100000.0d)));

    public static final vm a(b40 b40Var, cbz cbzVar) {
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterable iterableB;
        int i;
        b40Var.getClass();
        cbzVar.getClass();
        List<abz> tracks = b40Var.getTracks();
        ArrayList arrayList3 = new ArrayList(jz4.q(10, tracks));
        Iterator<T> it2 = tracks.iterator();
        while (it2.hasNext()) {
            List<lci> lineTimedSegments = ((abz) it2.next()).getLineTimedSegments();
            lineTimedSegments.getClass();
            List<lci> list = lineTimedSegments;
            ArrayList arrayList4 = new ArrayList(jz4.q(10, list));
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((lci) it3.next()).getPolyline());
            }
            arrayList3.add(arrayList4);
        }
        Iterator it4 = arrayList3.iterator();
        int i2 = 0;
        while (true) {
            String str = null;
            if (!it4.hasNext()) {
                if (i2 > 0) {
                    arrayList = new ArrayList(jz4.q(10, arrayList3));
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        List<vtq> list2 = (List) it5.next();
                        ArrayList arrayList5 = new ArrayList();
                        for (vtq vtqVar : list2) {
                            Double dValueOf = Double.valueOf(100000.0d);
                            if (cbzVar == cbz.Strict) {
                                iterableB = b(vtqVar);
                                if (iterableB == null) {
                                    iterableB = y9a.b;
                                }
                                it = it5;
                            } else {
                                String ndimensionalData = vtqVar != null ? vtqVar.getNdimensionalData() : str;
                                String pointsData = vtqVar != null ? vtqVar.getPointsData() : str;
                                if (!(pointsData == null || StringsKt.T(pointsData)) || ndimensionalData == null || StringsKt.T(ndimensionalData)) {
                                    it = it5;
                                    ArrayList arrayListB = b(vtqVar);
                                    if (arrayListB == null) {
                                        String indexedElevationData = vtqVar != null ? vtqVar.getIndexedElevationData() : null;
                                        if (indexedElevationData == null) {
                                            indexedElevationData = "";
                                        }
                                        cuq cuqVarD = l3j.D(indexedElevationData, a);
                                        guq guqVar = cuqVarD.b;
                                        String pointsData2 = vtqVar != null ? vtqVar.getPointsData() : null;
                                        cuq cuqVarD2 = l3j.D(pointsData2 != null ? pointsData2 : "", new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
                                        guq guqVar2 = cuqVarD2.b;
                                        int iA = guqVar.a(fg9.REFERENCE_INDEX);
                                        int iA2 = guqVar.a(fg9.ELEVATION);
                                        double[][] dArr = cuqVarD.a;
                                        int iA3 = rjk.a(dArr.length);
                                        if (iA3 < 16) {
                                            iA3 = 16;
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA3);
                                        for (double[] dArr2 : dArr) {
                                            linkedHashMap.put(Integer.valueOf(gmk.a(dArr2[iA])), Double.valueOf(dArr2[iA2]));
                                        }
                                        int iA4 = guqVar2.a(fg9.LATITUDE);
                                        int iA5 = guqVar2.a(fg9.LONGITUDE);
                                        double[][] dArr3 = cuqVarD2.a;
                                        arrayList2 = new ArrayList(dArr3.length);
                                        int length = dArr3.length;
                                        int i3 = 0;
                                        int i4 = 0;
                                        while (i3 < length) {
                                            double[] dArr4 = dArr3[i3];
                                            arrayList2.add(new vie(dArr4[iA4], dArr4[iA5], (Double) linkedHashMap.get(Integer.valueOf(i4))));
                                            i3++;
                                            i4++;
                                        }
                                    } else {
                                        iterableB = arrayListB;
                                    }
                                } else {
                                    fg9 fg9Var = fg9.LATITUDE;
                                    fg9 fg9Var2 = fg9.LONGITUDE;
                                    fg9 fg9Var3 = fg9.ELEVATION;
                                    fg9 fg9Var4 = fg9.TIMESTAMP;
                                    fg9 fg9Var5 = fg9.HACCURACY;
                                    it = it5;
                                    cuq cuqVarD3 = l3j.D(ndimensionalData, new guq(iz4.j(fg9Var, fg9Var2, fg9Var3, fg9Var4, fg9Var5, fg9Var5), iz4.j(dValueOf, dValueOf, dValueOf, Double.valueOf(100.0d), dValueOf, dValueOf)));
                                    guq guqVar3 = cuqVarD3.b;
                                    int iA6 = guqVar3.a(fg9Var);
                                    int iA7 = guqVar3.a(fg9Var2);
                                    int iA8 = guqVar3.a(fg9Var3);
                                    double[][] dArr5 = cuqVarD3.a;
                                    arrayList2 = new ArrayList(dArr5.length);
                                    for (double[] dArr6 : dArr5) {
                                        arrayList2.add(new vie(dArr6[iA6], dArr6[iA7], Double.valueOf(dArr6[iA8])));
                                    }
                                }
                                iterableB = arrayList2;
                            }
                            oz4.w(arrayList5, iterableB);
                            it5 = it;
                            str = null;
                        }
                        arrayList.add(arrayList5);
                        str = null;
                    }
                } else {
                    List<abz> tracks2 = b40Var.getTracks();
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, tracks2));
                    Iterator<T> it6 = tracks2.iterator();
                    while (it6.hasNext()) {
                        List<lci> lineTimedSegments2 = ((abz) it6.next()).getLineTimedSegments();
                        lineTimedSegments2.getClass();
                        ArrayList<lbz> arrayList7 = new ArrayList();
                        Iterator<T> it7 = lineTimedSegments2.iterator();
                        while (it7.hasNext()) {
                            List<lbz> trackPointLocationList = ((lci) it7.next()).getTrackPointLocationList();
                            trackPointLocationList.getClass();
                            oz4.w(arrayList7, CollectionsKt.M0(trackPointLocationList));
                        }
                        ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList7));
                        for (lbz lbzVar : arrayList7) {
                            arrayList8.add(new vie(lbzVar.getLatitude(), lbzVar.getLongitude(), Double.valueOf(lbzVar.getAltitude())));
                        }
                        arrayList6.add(arrayList8);
                    }
                    arrayList = arrayList6;
                }
                return new vm(arrayList);
            }
            List list3 = (List) it4.next();
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                i = 0;
            } else {
                Iterator it8 = list3.iterator();
                i = 0;
                while (it8.hasNext()) {
                    if (((vtq) it8.next()) != null && (i = i + 1) < 0) {
                        iz4.o();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
    }

    public static final ArrayList b(vtq vtqVar) {
        Double dValueOf = Double.valueOf(100000.0d);
        String indexedElevationData = vtqVar != null ? vtqVar.getIndexedElevationData() : null;
        if (indexedElevationData == null) {
            indexedElevationData = "";
        }
        fg9 fg9Var = fg9.REFERENCE_INDEX;
        fg9 fg9Var2 = fg9.ELEVATION;
        cuq cuqVarD = l3j.D(indexedElevationData, new guq(iz4.j(fg9Var, fg9Var2), iz4.j(dValueOf, dValueOf)));
        double[][] dArr = cuqVarD.a;
        String pointsData = vtqVar != null ? vtqVar.getPointsData() : null;
        String str = pointsData != null ? pointsData : "";
        fg9 fg9Var3 = fg9.LATITUDE;
        fg9 fg9Var4 = fg9.LONGITUDE;
        cuq cuqVarD2 = l3j.D(str, new guq(iz4.j(fg9Var3, fg9Var4), iz4.j(dValueOf, dValueOf)));
        guq guqVar = cuqVarD2.b;
        double[][] dArr2 = cuqVarD2.a;
        if (dArr.length != dArr2.length) {
            return null;
        }
        int iA = cuqVarD.b.a(fg9Var2);
        int iA2 = guqVar.a(fg9Var3);
        int iA3 = guqVar.a(fg9Var4);
        int iMin = Math.min(dArr.length, dArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            double[] dArr3 = dArr[i];
            double[] dArr4 = dArr2[i];
            arrayList.add(new vie(dArr4[iA2], dArr4[iA3], Double.valueOf(dArr3[iA])));
        }
        return arrayList;
    }
}
