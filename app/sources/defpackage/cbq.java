package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.location.Location;
import android.net.Uri;
import android.os.HandlerThread;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;
import com.alltrails.alltrails.ui.referral.dashboard.ReferralDashboardFragment;
import com.alltrails.alltrails.ui.referral.howitworks.ReferralHowItWorksFragment;
import com.alltrails.alltrails.ui.settings.contacts.remove.RemoveContactsFragment;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import io.netty.handler.codec.http.HttpConstants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cbq extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cbq(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new cbq((Function1) this.i, (jaq) obj2, continuation, (byte) 0);
            case 1:
                cbq cbqVar = new cbq(obj2, continuation, (byte) 1);
                cbqVar.i = obj;
                return cbqVar;
            case 2:
                cbq cbqVar2 = new cbq(obj2, continuation, (byte) 2);
                cbqVar2.i = obj;
                return cbqVar2;
            case 3:
                return new cbq((ko40) this.i, (Uri) obj2, continuation, (byte) 3);
            case 4:
                return new cbq((View) this.i, (Function2) obj2, continuation, (byte) 4);
            case 5:
                cbq cbqVar3 = new cbq(obj2, continuation, (byte) 5);
                cbqVar3.i = obj;
                return cbqVar3;
            case 6:
                cbq cbqVar4 = new cbq(obj2, continuation, (byte) 6);
                cbqVar4.i = obj;
                return cbqVar4;
            case 7:
                cbq cbqVar5 = new cbq(continuation, obj2, (byte) 7);
                cbqVar5.i = obj;
                return cbqVar5;
            case 8:
                return new cbq((kif) this.i, (Function0) obj2, continuation, (byte) 8);
            case 9:
                cbq cbqVar6 = new cbq(obj2, continuation, (byte) 9);
                cbqVar6.i = obj;
                return cbqVar6;
            case 10:
                return new cbq((fzr) this.i, (ArrayList) obj2, continuation, (byte) 10);
            case 11:
                cbq cbqVar7 = new cbq(obj2, continuation, (byte) 11);
                cbqVar7.i = obj;
                return cbqVar7;
            case 12:
                cbq cbqVar8 = new cbq(obj2, continuation, (byte) 12);
                cbqVar8.i = obj;
                return cbqVar8;
            case 13:
                cbq cbqVar9 = new cbq((dfs) obj2, continuation, HttpConstants.CR);
                cbqVar9.i = obj;
                return cbqVar9;
            case 14:
                cbq cbqVar10 = new cbq(continuation, obj2, (byte) 14);
                cbqVar10.i = obj;
                return cbqVar10;
            case 15:
                return new cbq((mgs) this.i, (b40) obj2, continuation, (byte) 15);
            case 16:
                cbq cbqVar11 = new cbq(obj2, continuation, (byte) 16);
                cbqVar11.i = obj;
                return cbqVar11;
            case 17:
                cbq cbqVar12 = new cbq(continuation, obj2, (byte) 17);
                cbqVar12.i = obj;
                return cbqVar12;
            case 18:
                cbq cbqVar13 = new cbq(continuation, obj2, (byte) 18);
                cbqVar13.i = obj;
                return cbqVar13;
            case 19:
                cbq cbqVar14 = new cbq(continuation, obj2, (byte) 19);
                cbqVar14.i = obj;
                return cbqVar14;
            case 20:
                cbq cbqVar15 = new cbq(obj2, continuation, (byte) 20);
                cbqVar15.i = obj;
                return cbqVar15;
            case 21:
                return new cbq((jj5) this.i, (k7i) obj2, continuation, (byte) 21);
            case 22:
                return new cbq((zys) this.i, (uys) obj2, continuation, (byte) 22);
            case 23:
                return new cbq((zys) this.i, (k92) obj2, continuation, (byte) 23);
            case 24:
                cbq cbqVar16 = new cbq(continuation, obj2, (byte) 24);
                cbqVar16.i = obj;
                return cbqVar16;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                cbq cbqVar17 = new cbq(obj2, continuation, (byte) 25);
                cbqVar17.i = obj;
                return cbqVar17;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new cbq((ReportConditionsActivity) this.i, (dol) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new cbq((ov9) this.i, (p12) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new cbq((k3l) this.i, (String) obj2, continuation, (byte) 28);
            default:
                return new cbq((Function1) this.i, (nyr) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((cbq) create((yaq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((cbq) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((cbq) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((cbq) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((cbq) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((cbq) create((hia) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((cbq) create((o4s) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((cbq) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((cbq) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((cbq) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((cbq) create((dez) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((cbq) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((cbq) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((cbq) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((cbq) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((cbq) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((cbq) create((Boolean) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((cbq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:229:0x074c  */
    /* JADX WARN: Code duplicated, block: B:234:0x077f A[Catch: all -> 0x07b6, TryCatch #4 {all -> 0x07b6, blocks: (B:231:0x0765, B:232:0x0779, B:234:0x077f, B:236:0x0791, B:241:0x079b, B:243:0x07a1, B:246:0x07aa, B:249:0x07b9, B:250:0x07c1), top: B:300:0x0765 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x07a1 A[Catch: all -> 0x07b6, TryCatch #4 {all -> 0x07b6, blocks: (B:231:0x0765, B:232:0x0779, B:234:0x077f, B:236:0x0791, B:241:0x079b, B:243:0x07a1, B:246:0x07aa, B:249:0x07b9, B:250:0x07c1), top: B:300:0x0765 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:259:0x07e6 A[LOOP:10: B:257:0x07e0->B:259:0x07e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:300:0x0765 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v51, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v52, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [y9a] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v53 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws IOException {
        Object obj2;
        LinkedHashMap linkedHashMap;
        Cursor cursorQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        String string;
        String strH;
        Object obj3;
        Object obj4;
        String string2;
        Object value;
        yyr yyrVarB;
        boolean z;
        Object fctVar;
        ?? arrayList;
        isb isbVar;
        Object value2;
        Object value3;
        Object fctVar2;
        ArrayList<Pair> arrayList2;
        Object fctVar3;
        Long lP0;
        long jLongValue = 0;
        byte b = 10;
        ?? r7 = 0;
        Object obj5 = null;
        listC = null;
        List listC = null;
        ?? arrayList3 = 0;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) this.i).invoke((jaq) this.j);
                return Unit.a;
            case 1:
                yaq yaqVar = (yaq) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (yaqVar instanceof waq) {
                    jbq jbqVar = (jbq) this.j;
                    hz0 hz0Var = jbqVar.e;
                    haq haqVar = ((waq) yaqVar).c;
                    hz0Var.getClass();
                    hz0Var.b(new raq(jbqVar.h, haqVar.a, haqVar.b, haqVar.c));
                }
                return Unit.a;
            case 2:
                List list = (List) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                acq acqVar = (acq) this.j;
                Feature feature = (Feature) CollectionsKt.firstOrNull(acqVar.c());
                CopyOnWriteArrayList copyOnWriteArrayList = acqVar.i;
                copyOnWriteArrayList.clear();
                CopyOnWriteArrayList copyOnWriteArrayList2 = acqVar.j;
                copyOnWriteArrayList2.clear();
                List<pd00> list2 = list;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                for (pd00 pd00Var : list2) {
                    k8j location = pd00Var.getLocation();
                    location.getClass();
                    Feature featureFromGeometry = Feature.fromGeometry(hzg.b0(location), (JsonObject) r7, UUID.randomUUID().toString());
                    featureFromGeometry.addStringProperty("path", "overlay.photos");
                    featureFromGeometry.addBooleanProperty("selected", Boolean.FALSE);
                    featureFromGeometry.addNumberProperty("local_id", new Long(pd00Var.getLocalId()));
                    featureFromGeometry.addNumberProperty("remote_id", new Long(pd00Var.getRemoteId()));
                    arrayList4.add(featureFromGeometry);
                    feature = feature;
                    r7 = 0;
                }
                Feature feature2 = feature;
                copyOnWriteArrayList.addAll(arrayList4);
                copyOnWriteArrayList2.addAll(list);
                wje wjeVar = acqVar.k;
                if (wjeVar != null) {
                    FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
                    featureCollectionFromFeatures.getClass();
                    HandlerThread handlerThread = wje.j;
                    wjeVar.g(featureCollectionFromFeatures, "");
                }
                if (copyOnWriteArrayList.isEmpty()) {
                    acqVar.c.a.g(new uak("overlay.photos", copyOnWriteArrayList2, 0L));
                } else if (feature2 != null) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            Feature feature3 = feature2;
                            if (Intrinsics.f(((Feature) next).getNumberProperty("remote_id"), feature3.getNumberProperty("remote_id"))) {
                                obj2 = next;
                            } else {
                                feature2 = feature3;
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    Feature feature4 = (Feature) obj2;
                    if (feature4 == null) {
                        feature4 = (Feature) CollectionsKt.firstOrNull(copyOnWriteArrayList);
                    }
                    acqVar.g(feature4);
                }
                return Unit.a;
            case 3:
                String str = "";
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ko40 ko40Var = (ko40) this.i;
                Uri uri = (Uri) this.j;
                ko40Var.getClass();
                if (Intrinsics.f(uri.getAuthority(), "com.android.contacts")) {
                    List<String> pathSegments = uri.getPathSegments();
                    pathSegments.getClass();
                    if (Intrinsics.f(CollectionsKt.firstOrNull(pathSegments), "data")) {
                        Cursor cursorQuery2 = ((ContentResolver) ko40Var.e).query((Uri) this.j, ko40.i, null, null, null);
                        if (cursorQuery2 != null) {
                            try {
                                if (cursorQuery2.moveToFirst()) {
                                    String string3 = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow("data1"));
                                    String string4 = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow("display_name"));
                                    if (string4 != null) {
                                        str = string4;
                                    }
                                    String strH2 = ko40.H("vnd.android.cursor.item/email_v2", string3);
                                    if (strH2 != null) {
                                        listC = a.c(new t96(a.c(strH2), new ts10(str)));
                                    }
                                    break;
                                }
                                cursorQuery2.close();
                                arrayList3 = listC;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    vbh.o(cursorQuery2, th);
                                    throw th2;
                                }
                            }
                        }
                        if (arrayList3 == 0) {
                            arrayList3 = y9a.b;
                        }
                    } else {
                        Uri uri2 = (Uri) this.j;
                        linkedHashMap = new LinkedHashMap();
                        cursorQuery = ((ContentResolver) ko40Var.e).query(uri2, ko40.h, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("lookup");
                                columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("display_name");
                                columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("mimetype");
                                columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("data1");
                                while (cursorQuery.moveToNext()) {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                    strH = ko40.H(cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4));
                                    if (string != null && !StringsKt.T(string) && strH != null) {
                                        obj3 = linkedHashMap.get(string);
                                        obj4 = obj3;
                                        if (obj3 == null) {
                                            string2 = cursorQuery.getString(columnIndexOrThrow2);
                                            if (string2 == null) {
                                                string2 = "";
                                            }
                                            v96 v96Var = new v96(string2, new ArrayList());
                                            linkedHashMap.put(string, v96Var);
                                            obj4 = v96Var;
                                        }
                                        ((v96) obj4).b.add(strH);
                                    }
                                }
                                Unit unit = Unit.a;
                                cursorQuery.close();
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    vbh.o(cursorQuery, th3);
                                    throw th4;
                                }
                            }
                        }
                        Collection<v96> collectionValues = linkedHashMap.values();
                        arrayList3 = new ArrayList(jz4.q(10, collectionValues));
                        for (v96 v96Var2 : collectionValues) {
                            arrayList3.add(new t96(CollectionsKt.M0(CollectionsKt.P0(v96Var2.b)), new ts10(v96Var2.a)));
                        }
                    }
                } else {
                    Uri uri3 = (Uri) this.j;
                    linkedHashMap = new LinkedHashMap();
                    cursorQuery = ((ContentResolver) ko40Var.e).query(uri3, ko40.h, null, null, null);
                    if (cursorQuery != null) {
                        columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("lookup");
                        columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("display_name");
                        columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("mimetype");
                        columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("data1");
                        while (cursorQuery.moveToNext()) {
                            string = cursorQuery.getString(columnIndexOrThrow);
                            strH = ko40.H(cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4));
                            if (string != null) {
                                obj3 = linkedHashMap.get(string);
                                obj4 = obj3;
                                if (obj3 == null) {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    v96 v96Var3 = new v96(string2, new ArrayList());
                                    linkedHashMap.put(string, v96Var3);
                                    obj4 = v96Var3;
                                }
                                ((v96) obj4).b.add(strH);
                            }
                        }
                        Unit unit2 = Unit.a;
                        cursorQuery.close();
                    }
                    Collection<v96> collectionValues2 = linkedHashMap.values();
                    arrayList3 = new ArrayList(jz4.q(10, collectionValues2));
                    while (r0.hasNext()) {
                        arrayList3.add(new t96(CollectionsKt.M0(CollectionsKt.P0(v96Var2.b)), new ts10(v96Var2.a)));
                    }
                }
                ws10 ws10Var = ((s9) ko40Var.c).a.k;
                ws10Var.getClass();
                return new u96(u96.CONTACT_BOOK, arrayList3, new k3q(a.c("mailto:" + ((Object) ws10Var.l()))));
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                View view = (View) this.i;
                Object tag = view.getTag();
                zhq zhqVar = tag instanceof zhq ? (zhq) tag : null;
                if (zhqVar != null) {
                    Function2 function2 = (Function2) this.j;
                    if (((m2b) zhqVar).u(27)) {
                        function2.invoke(zhqVar, view);
                    }
                    view.setTag(null);
                }
                return Unit.a;
            case 5:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ikq ikqVar = (ikq) this.j;
                ikqVar.getClass();
                d0r d0rVar = new d0r(rr4.l("plus_education_", ikqVar.getKey()));
                Boolean bool = Boolean.TRUE;
                ghlVar.getClass();
                ghlVar.f(d0rVar, bool);
                return Unit.a;
            case 6:
                List<ikq> list3 = (List) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                skq skqVar = (skq) this.j;
                for (ikq ikqVar2 : list3) {
                    SnapshotStateList snapshotStateList = skqVar.h;
                    ListIterator listIterator = snapshotStateList.listIterator();
                    int i = 0;
                    while (true) {
                        uei ueiVar = (uei) listIterator;
                        if (ueiVar.hasNext()) {
                            rzk rzkVar = (rzk) ueiVar.next();
                            if (!(rzkVar instanceof pzk) || !Intrinsics.f(((pzk) rzkVar).a.d, ikqVar2.getKey())) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i != -1) {
                        Object obj6 = snapshotStateList.get(i);
                        obj6.getClass();
                        fkq fkqVar = ((pzk) obj6).a;
                        fkqVar.getClass();
                        snapshotStateList.set(i, new pzk(fkqVar, true));
                    } else {
                        y.h("PlusEducationViewModel", "Invalid topic key returned completed: " + ikqVar2);
                    }
                }
                return Unit.a;
            case 7:
                Object obj7 = this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xi9) obj7).a((ProfileActivity) this.j);
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((dfq) ((kif) this.i)).a(0);
                ((Function0) this.j).invoke();
                return Unit.a;
            case 9:
                hia hiaVar = (hia) this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((dpr) this.j).g.c(hia.Companion.serializer(), hiaVar);
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fzr fzrVar = (fzr) this.i;
                ArrayList arrayList5 = (ArrayList) this.j;
                List list4 = (List) CollectionsKt.firstOrNull(arrayList5);
                if (list4 != null && ((Location) CollectionsKt.firstOrNull(list4)) != null) {
                    File file = new File(fzrVar.f.getFilesDir(), "gpx_exports");
                    file.mkdirs();
                    File file2 = new File(file, "debug_gps_recording.gpx");
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), Charsets.UTF_8), 8192);
                    try {
                        fzr.c(bufferedWriter, arrayList5);
                        Unit unit3 = Unit.a;
                        bufferedWriter.close();
                        tfj.i(fzrVar.g.a(), "RawGpsFileRecorder", rr4.l("Debug GPX written: ", file2.getAbsolutePath()), null, 12);
                        e6x e6xVar = fzrVar.h;
                        do {
                            value = e6xVar.getValue();
                            zyr zyrVar = (zyr) value;
                            yyrVarB = fzrVar.b();
                            z = zyrVar.a;
                            zyrVar.getClass();
                        } while (!e6xVar.k(value, new zyr(z, yyrVarB)));
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            vbh.o(bufferedWriter, th5);
                            throw th6;
                        }
                    }
                }
                return Unit.a;
            case 11:
                o4s o4sVar = (o4s) this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj tfjVar = ((i4s) this.j).c;
                o4sVar.getClass();
                tfjVar.getClass();
                try {
                    ect ectVar = gct.c;
                    n4s n4sVar = o4sVar.a;
                    String str2 = n4sVar != null ? n4sVar.a : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    List<vi00> list5 = o4sVar.b;
                    if (list5 != null) {
                        arrayList = new ArrayList();
                        for (vi00 vi00Var : list5) {
                            vi00 vi00Var2 = vi00Var.getType() == vi00.e.Trail ? vi00Var : null;
                            if (vi00Var2 != null) {
                                Object objC = yi00.c(vi00Var2);
                                Throwable thB = gct.b(objC);
                                if (thB != null) {
                                    Object id = vi00Var.getId();
                                    if (id == null) {
                                        id = "UNKNOWN";
                                    }
                                    tfj.h(tfjVar, "RecentTrailsResponseApiModelToDomain", "Couldn't convert recent trail, remote ID " + id, thB, null, null, 24);
                                }
                                if (objC instanceof fct) {
                                    objC = null;
                                }
                                isbVar = (isb) objC;
                            } else {
                                isbVar = null;
                            }
                            if (isbVar != null) {
                                arrayList.add(isbVar);
                            }
                        }
                    } else {
                        arrayList = y9a.b;
                    }
                    fctVar = new p4s(str2, arrayList);
                    break;
                } catch (Throwable th7) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th7);
                }
                hzg.W(fctVar);
                return fctVar;
            case 12:
                List list6 = (List) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) this.j;
                cv5 cv5Var = RecordingDetailFragment.P;
                recordingDetailFragment.f0().C6(list6);
                return Unit.a;
            case 13:
                Pair pair = (Pair) this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b40 b40Var = (b40) pair.b;
                boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
                dfs dfsVar = (dfs) this.j;
                dfsVar.n.getClass();
                boolean zM = e0t.M(b40Var);
                e6x e6xVar2 = dfsVar.x;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, ecs.a((ecs) value2, false, false, null, null, 0L, null, null, null, false, null, 0, null, null, false, null, 0, null, null, null, 0.0f, null, false, null, false, null, null, zM, false, null, -134217729)));
                do {
                    value3 = e6xVar2.getValue();
                } while (!e6xVar2.k(value3, ecs.a((ecs) value3, false, false, null, null, 0L, null, null, null, false, null, 0, null, null, false, null, 0, null, null, null, 0.0f, null, false, null, false, null, null, false, zBooleanValue && zM, null, -268435457)));
                return Unit.a;
            case 14:
                Object obj8 = this.i;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((cgs) obj8).a((RecordingEditFragment) this.j);
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mgs mgsVar = (mgs) this.i;
                fn3 fn3Var = mgsVar.e;
                b40 b40Var2 = (b40) this.j;
                mgsVar.q.k(CollectionsKt.M0(fn3Var.a(b40Var2.getMapPhotos(), b40Var2.getProfilePhotoId())));
                return Unit.a;
            case 16:
                dez dezVar = (dez) this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                bhs bhsVar = (bhs) this.j;
                try {
                    ect ectVar3 = gct.c;
                    bhsVar.d(dezVar);
                    fctVar2 = Unit.a;
                    break;
                } catch (Throwable th8) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th8);
                }
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 != null) {
                    tfj.k(bhsVar.d.a(), "RecordingNotificationViewController", "Error handling track recording state changed", thB2, null, null, 24);
                }
                return Unit.a;
            case 17:
                Object obj9 = this.i;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y.e("RecordingTelemetryFragment", "trackRecorderStateSubject");
                ((RecordingTelemetryFragment) this.j).z.g(new mis((dez) obj9));
                return Unit.a;
            case 18:
                Object obj10 = this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj10).a((ReferralDashboardFragment) this.j);
                return Unit.a;
            case 19:
                Object obj11 = this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj11).a((ReferralHowItWorksFragment) this.j);
                return Unit.a;
            case 20:
                String str3 = (String) this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ums umsVar = (ums) this.j;
                e6x e6xVar3 = umsVar.g;
                rms rmsVar = umsVar.d;
                qms qmsVarB6 = umsVar.B6();
                rmsVar.getClass();
                qmsVarB6.getClass();
                str3.getClass();
                qms qmsVarC = qms.c(qmsVarB6, null, str3, 1);
                e6xVar3.getClass();
                e6xVar3.m(null, qmsVarC);
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jj5 jj5Var = (jj5) this.i;
                jj5Var.d = (k7i) this.j;
                jj5Var.a();
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zys zysVar = (zys) this.i;
                uys uysVar = (uys) this.j;
                Map map = uysVar.a;
                long j = uysVar.b;
                long j2 = uysVar.c;
                synchronized (zysVar.i) {
                    LinkedHashMap linkedHashMap2 = zysVar.j;
                    arrayList2 = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        arrayList2.add(new Pair((String) entry.getKey(), CollectionsKt.M0((List) entry.getValue())));
                    }
                }
                for (Pair pair2 : arrayList2) {
                    String str4 = (String) pair2.b;
                    List list7 = (List) pair2.c;
                    LinkedHashMap linkedHashMapF = zys.f(str4, map);
                    Iterator it2 = list7.iterator();
                    while (it2.hasNext()) {
                        ((wys) it2.next()).a(linkedHashMapF, j, j2);
                    }
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zys zysVar2 = (zys) this.i;
                String str5 = ((k92) this.j).a;
                zgj zgjVar = zysVar2.h;
                try {
                    ect ectVar5 = gct.c;
                    LinkedHashMap linkedHashMapD = zysVar2.d();
                    if (linkedHashMapD != null) {
                        LinkedHashMap linkedHashMapF2 = zys.f(str5, linkedHashMapD);
                        String strC = ((l91) zysVar2.f).c(cax.REMOTE_CONFIG_TIMESTAMP);
                        if (strC != null && (lP0 = StringsKt.p0(10, strC)) != null) {
                            jLongValue = lP0.longValue();
                        }
                        StringBuilder sb = new StringBuilder("Retrieved stored config for ");
                        sb.append(str5);
                        sb.append(" with ");
                        sb.append(linkedHashMapF2 != null ? linkedHashMapF2.size() : 0);
                        sb.append(" properties");
                        zgjVar.debug(sb.toString());
                        fctVar3 = new qys(linkedHashMapF2, jLongValue);
                    } else {
                        fctVar3 = null;
                    }
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th9) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th9);
                }
                Throwable thB3 = gct.b(fctVar3);
                if (thB3 == null) {
                    obj5 = fctVar3;
                } else {
                    StringBuilder sbU = u.u("Failed to retrieve stored config data for ", str5, ": ");
                    sbU.append(thB3.getMessage());
                    zgjVar.error(sbU.toString());
                }
                return (qys) obj5;
            case 24:
                Object obj12 = this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj12).a((RemoveContactsFragment) this.j);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Boolean bool2 = (Boolean) this.i;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z2 = !bool2.booleanValue();
                c1t c1tVar = (c1t) this.j;
                c1tVar.d.I4(new le2(z2, (Object) c1tVar, (byte) 9));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ReportConditionsActivity reportConditionsActivity = (ReportConditionsActivity) this.i;
                ln1.f0(vbh.B(reportConditionsActivity.getLifecycle()), null, null, new riq((Object) reportConditionsActivity, this.j, (Continuation) r7, (byte) 29), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                p12 p12Var = (p12) this.j;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ov9 ov9Var = (ov9) this.i;
                lc8 lc8Var = (lc8) ov9Var.b;
                Long l = (Long) khg.x0(lc8Var.a, true, false, new xb8((byte) 8));
                long j3 = 4611686018427387903L;
                if (l != null) {
                    long jLongValue2 = l.longValue() + 1;
                    if (jLongValue2 >= 4611686018427387903L) {
                        j3 = jLongValue2;
                    }
                }
                long j4 = j3;
                String name = p12Var.getName();
                String strS = ((evg) ov9Var.c).S(p12Var.d().b);
                String strName = p12Var.d().c.name();
                String strName2 = p12Var.d().d.name();
                String string5 = p12Var.c().toString();
                string5.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                vu9 vu9Var = wu9.c;
                List list8 = (List) khg.x0(lc8Var.a, false, true, new yb8((Object) lc8Var, (Object) new fc8[]{new fc8(j4, name, strS, strName, string5, strName2, "Requested", 0, wu9.f(bb20.G0(1, cv9.DAYS)) + jCurrentTimeMillis)}, (byte) 7));
                List listA = p12Var.a();
                ArrayList arrayList6 = new ArrayList(jz4.q(10, listA));
                Iterator it3 = listA.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(new gc8(((Number) it3.next()).longValue(), ((Number) CollectionsKt.U(list8)).longValue()));
                }
                return list8;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dc8 dc8Var = (dc8) ((k3l) this.i).c;
                String str6 = (String) this.j;
                dc8Var.getClass();
                str6.getClass();
                return (Long) khg.x0(dc8Var.a, true, false, new uk(str6, (byte) 17));
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) this.i).invoke(new gkt(((nyr) this.j).d.size()));
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cbq(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cbq(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
