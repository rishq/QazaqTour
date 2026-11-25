package defpackage;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.view.SurfaceView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.apiclient.EndpointGetMaps;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import com.mapbox.maps.MapView;
import io.ktor.server.application.ServerConfigBuilder;
import io.ktor.server.engine.EmbeddedServerKt;
import io.netty.handler.codec.http.HttpConstants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ai implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ai(ArrayList arrayList, cls clsVar, List list, int i, pwh pwhVar) {
        this.b = (byte) 21;
        this.c = arrayList;
        this.d = clsVar;
        this.e = list;
        this.f = pwhVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00c5 A[Catch: Exception -> 0x00f7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f7, blocks: (B:22:0x00bf, B:24:0x00c5), top: B:31:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00c5, please report this as an issue */
    private final Object a(Object obj) {
        String str;
        Iterator it;
        hvp hvpVar = (hvp) this.c;
        List list = (List) this.d;
        jpi jpiVar = (jpi) this.e;
        ihn ihnVar = (ihn) this.f;
        UserListCollectionResponse userListCollectionResponse = (UserListCollectionResponse) obj;
        hvpVar.e("Network request complete");
        if (userListCollectionResponse == null || userListCollectionResponse.getUserLists() == null) {
            try {
                it = list.iterator();
                str = "";
                while (it.hasNext()) {
                    try {
                        str = str + String.format(Locale.getDefault(), "%d, ", Arrays.copyOf(new Object[]{Long.valueOf(((Number) it.next()).longValue())}, 1));
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                str = "";
            }
            ihnVar.b(new RuntimeException("Unable to retrieve lists: " + str + " - " + userListCollectionResponse));
        } else {
            List<UserListCollectionResponse.NetworkUserList> userLists = userListCollectionResponse.getUserLists();
            userLists.getClass();
            if (userLists.isEmpty()) {
                it = list.iterator();
                str = "";
                while (it.hasNext()) {
                    str = str + String.format(Locale.getDefault(), "%d, ", Arrays.copyOf(new Object[]{Long.valueOf(((Number) it.next()).longValue())}, 1));
                }
                ihnVar.b(new RuntimeException("Unable to retrieve lists: " + str + " - " + userListCollectionResponse));
            } else {
                byte b = 2;
                if (list.size() != userListCollectionResponse.getUserLists().size()) {
                    Iterator it2 = list.iterator();
                    String strJ = "";
                    while (it2.hasNext()) {
                        strJ = d6e.j(((Number) it2.next()).longValue(), strJ, ",");
                    }
                    Iterator<UserListCollectionResponse.NetworkUserList> it3 = userListCollectionResponse.getUserLists().iterator();
                    while (it3.hasNext()) {
                        strJ = d6e.j(it3.next().getRemoteId(), strJ, ",");
                    }
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    y.h("ListWorker", String.format(locale, "Not all lists retrieved.  Requested: %s.  Provided: %s", Arrays.copyOf(new Object[]{strJ, ""}, 2)));
                }
                jpiVar.p0(ihnVar, userListCollectionResponse);
                jq6.n0(new vf3(new z5e((Object) list, userListCollectionResponse.getUserLists().get(0).user.getRemoteId(), (Object) jpiVar, (byte) 4), b));
                ihnVar.a();
            }
        }
        hvpVar.b("");
        return Unit.a;
    }

    private final Object b(Object obj) {
        olw olwVar = (olw) this.c;
        v1k v1kVar = (v1k) this.d;
        fdk fdkVar = (fdk) this.e;
        s0k s0kVar = (s0k) this.f;
        s0k s0kVar2 = (s0k) obj;
        s0kVar2.getClass();
        if (olwVar == null) {
            v1kVar.Y(new d1k(s0kVar2.b, s0kVar2.a));
        }
        return s0kVar2.e == r0k.MAPBOX.getDatabaseValue() ? v1kVar.v.e(fdkVar, s0kVar2, olwVar, null) : new ie5(new IllegalArgumentException(fbu.f(s0kVar.e, "unknown store type requested: ")), (byte) 0);
    }

    private final Object c(Object obj) {
        sfk sfkVar = (sfk) this.c;
        tfj tfjVar = sfkVar.F;
        s5k s5kVar = sfkVar.z;
        hvp hvpVar = (hvp) this.d;
        b40 b40Var = (b40) this.e;
        ihn ihnVar = (ihn) this.f;
        MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) obj;
        if (cn3.Y(mapCollectionResponse)) {
            tfj.k(sfkVar.F, "MapWorker", "Error updating map", new RuntimeException(cn3.T(mapCollectionResponse.getErrors())), null, null, 24);
            s5kVar.c(hvpVar, b40Var.getLocalId());
            ihnVar.a();
        } else {
            List<b40> maps = mapCollectionResponse.getMaps();
            if (maps == null || !(!maps.isEmpty())) {
                tfj.c(tfjVar, "MapWorker", d6e.j(b40Var.getLocalId(), "Map Update: create localid ", " returned no map but no errors"), null, 12);
            } else {
                long localId = b40Var.getLocalId();
                long remoteId = mapCollectionResponse.getMaps().get(0).getRemoteId();
                StringBuilder sbP = fbu.p(localId, "Map Update: create localid ", " returned map remote id ");
                sbP.append(remoteId);
                tfj.c(tfjVar, "MapWorker", sbP.toString(), null, 12);
                mapCollectionResponse.getMaps().get(0).setLocalId(b40Var.getLocalId());
            }
            sfkVar.s0(new pni(ihnVar, (byte) 10), mapCollectionResponse, true, 100);
            s5kVar.c(hvpVar, b40Var.getLocalId());
            hvpVar.b("");
            ihnVar.a();
        }
        return Unit.a;
    }

    private final Object e(Object obj) {
        sfk sfkVar = (sfk) this.c;
        hvp hvpVar = (hvp) this.d;
        smk smkVar = (smk) this.e;
        String str = (String) this.f;
        MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) obj;
        if (mapCollectionResponse == MapCollectionResponse.NONE || mapCollectionResponse.getMaps() == null || mapCollectionResponse.getMaps().size() <= 0) {
            RuntimeException runtimeException = new RuntimeException(rr4.l("Unable to retrieve map by mapSlug ", str));
            if (!smkVar.c(runtimeException)) {
                eo1.E(runtimeException);
            }
        } else {
            List<b40> maps = mapCollectionResponse.getMaps();
            maps.getClass();
            List<b40> list = maps;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((b40) it.next()).getRemoteId()));
            }
            b5i b5iVar = sfkVar.s;
            s5k s5kVar = sfkVar.z;
            ArrayList arrayListV = ((v78) b5iVar).v(arrayList, false);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayListV));
            Iterator it2 = arrayListV.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((b40) it2.next()).getLocalId()));
            }
            s5kVar.b(hvpVar, arrayList2);
            sfkVar.s0(new qyj((Object) smkVar, (byte) 5), mapCollectionResponse, true, 100);
            s5kVar.d(hvpVar, arrayList2);
        }
        return Unit.a;
    }

    private final Object f(Object obj) {
        sfk sfkVar = (sfk) this.c;
        List list = (List) this.d;
        hvp hvpVar = (hvp) this.e;
        ihn ihnVar = (ihn) this.f;
        MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) obj;
        if (mapCollectionResponse == MapCollectionResponse.NONE || mapCollectionResponse.getMaps() == null || mapCollectionResponse.getMaps().size() <= 0) {
            ihnVar.b(new RuntimeException("Unable to retrieve map by remote id"));
        } else {
            b5i b5iVar = sfkVar.s;
            s5k s5kVar = sfkVar.z;
            ArrayList arrayListV = ((v78) b5iVar).v(list, false);
            ArrayList arrayList = new ArrayList(jz4.q(10, arrayListV));
            Iterator it = arrayListV.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((b40) it.next()).getLocalId()));
            }
            s5kVar.b(hvpVar, arrayList);
            sfkVar.s0(new pni(ihnVar, (byte) 11), mapCollectionResponse, true, 100);
            ihnVar.a();
            s5kVar.d(hvpVar, arrayList);
            hvpVar.b("");
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:318:0x0ad5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r14v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9, types: [y9a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SurfaceView surfaceViewC;
        ?? arrayList;
        owm owmVar;
        s16 s16Var;
        oen oenVar;
        String string;
        String string2;
        String string3;
        String string4;
        ak0 ak0Var;
        Long trailRemoteId;
        byte b = this.b;
        byte b2 = HttpConstants.CR;
        byte b3 = 27;
        byte b4 = 7;
        String string5 = "";
        byte b5 = 5;
        byte b6 = 2;
        byte b7 = 4;
        final ?? r14 = 0;
        mgi mgiVar = null;
        final byte b8 = 1;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                di diVar = (di) obj5;
                xtx xtxVar = (xtx) obj2;
                Function0 function0 = (Function0) obj4;
                Function0 function1 = (Function0) obj3;
                Context context = (Context) obj;
                context.getClass();
                FlyoverAnimationView flyoverAnimationView = new FlyoverAnimationView(context);
                ei eiVar = flyoverAnimationView.b;
                if (eiVar == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                ((fle) ut3.t0((MapView) eiVar.c)).p(new m1e((byte) 14));
                flyoverAnimationView.setUiModel(diVar.a);
                flyoverAnimationView.setCallbacks(new ci(flyoverAnimationView, xtxVar == null ? 0L : 1000L, function0, function1));
                if (xtxVar != null && (surfaceViewC = coj.C(flyoverAnimationView)) != null) {
                    ((nqw) xtxVar.c).setValue(surfaceViewC);
                }
                return flyoverAnimationView;
            case 1:
                pw pwVar = (pw) obj5;
                io1 io1Var = (io1) obj2;
                Long l = io1Var.i;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                xs5 xs5Var = pwVar.f;
                aih aihVar = pwVar.k;
                if (((zs5) xs5Var).j.c.isNativeCrashCaptureEnabled() || !pw.g(io1Var)) {
                    owu owuVar = new owu(io1Var.a, io1Var.c, io1Var.d, io1Var.e, io1Var.f, io1Var.g, io1Var.h, l, io1Var.k, io1Var.l, num, num2, io1Var.b);
                    kfj kfjVar = kfj.INFO;
                    String str = io1Var.j;
                    zti.y(ufyVar, owuVar, kfjVar, str == null ? "" : str, null, 24);
                }
                Set setG = ((t4w) aihVar).g("io.embrace.aeiHashCode");
                if (setG == null) {
                    setG = jaa.b;
                }
                ((t4w) aihVar).b(new ow(nuv.g(l + "_" + io1Var.m, setG), (byte) 0));
                return Unit.a;
            case 2:
                b42 b42Var = (b42) obj5;
                Function1 function2 = (Function1) obj2;
                u22 u22Var = (u22) obj4;
                ahz ahzVar = (ahz) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                if (b42Var.d != null) {
                    m0i.e(m0iVar, "areaTrailListHeader", null, new gh5(true, 2082978505, new pk(function2, b42Var, u22Var)), 2);
                }
                m0i.g(m0iVar, b42Var.f.b.size(), new wd1(b3), new gh5(true, -454054153, new e32(b42Var, ahzVar, r14)), 4);
                return Unit.a;
            case 3:
                v71 v71Var = (v71) obj5;
                jt3 jt3Var = (jt3) obj2;
                els elsVar = (els) obj4;
                owt owtVar = (owt) obj3;
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                long jE = jt3Var.b.e();
                Object obj6 = elsVar.b;
                if (!(obj6 instanceof bhw) || jE != ((bhw) obj6).a) {
                    v71Var.j();
                    o41.d(v71Var, owtVar.a(jt3Var.b.e(), jt3Var.b.getLayoutDirection(), jt3Var));
                    elsVar.b = new bhw(jt3Var.b.e());
                }
                rt60 rt60Var = dvhVar.b.c;
                long jO = rt60Var.o();
                rt60Var.k().q();
                try {
                    ((s0f) rt60Var.b).i(v71Var, 0);
                    dvhVar.a();
                    return Unit.a;
                } finally {
                    u.D(rt60Var, jO);
                }
            case 4:
                foj fojVar = (foj) obj2;
                nz5 nz5Var = (nz5) obj4;
                ((Set) obj).getClass();
                Map mapE = c0f.E((Activity) obj5);
                if (Intrinsics.f((Map) ((uhl) obj3).getValue(), mapE)) {
                    Collection collectionValues = mapE.values();
                    if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                        nz5Var.F6();
                    } else {
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            if (!((Boolean) it.next()).booleanValue()) {
                                fojVar.a(qlf.e, null);
                            }
                        }
                        nz5Var.F6();
                    }
                } else {
                    nz5Var.F6();
                }
                return Unit.a;
            case 5:
                oz5 oz5Var = (oz5) obj5;
                nz5 nz5Var2 = (nz5) obj2;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                oi5 oi5Var = new oi5((byte) 12);
                oi5 oi5Var2 = new oi5(b2);
                oi5 oi5Var3 = new oi5(b6);
                byte b9 = 3;
                oi5 oi5Var4 = new oi5(b9);
                gh5 gh5Var = new gh5(true, 543136647, new nb(oz5Var, nz5Var2, (dol) obj3, b9));
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar, uosVar.b(ub9.class), aaaVar, y9aVar, oi5Var, oi5Var2, oi5Var3, oi5Var4, gh5Var);
                uq50.s(vnlVar, uosVar.b(tb9.class), aaaVar, y9aVar, new oi5(b7), new oi5(b5), new oi5((byte) 6), new oi5(b4), new gh5(true, 2012415536, new nb(oz5Var, (Function0) obj4, nz5Var2, b7)));
                return Unit.a;
            case 6:
                vhi vhiVar = (vhi) obj5;
                l8i l8iVar = (l8i) vhiVar.e;
                Context context2 = (Context) vhiVar.c;
                x36 x36Var = (x36) obj2;
                Function0 function3 = (Function0) obj4;
                x16 x16Var = (x16) obj3;
                qyi qyiVar = (qyi) obj;
                vs5 vs5Var = ConnectionsFragment.r;
                qyiVar.getClass();
                x16Var.getClass();
                if (qyiVar instanceof kyi) {
                    kyi kyiVar = (kyi) qyiVar;
                    x16 x16Var2 = x16.NewFollowersContactList;
                    boolean z = x16Var != x16Var2;
                    boolean z2 = x16Var == x16Var2;
                    b06 b06Var = (b06) vhiVar.i;
                    b06Var.getClass();
                    owm owmVar2 = new owm(b06Var, x16Var);
                    n56 n56Var = (n56) kyiVar.a;
                    List list = n56Var.b;
                    int i = n56Var.a;
                    arrayList = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (true) {
                        ?? r24 = r14;
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            int i2 = (r24 == true ? 1 : 0) + 1;
                            if (r24 < 0) {
                                iz4.p();
                                throw null;
                            }
                            d26 d26Var = (d26) next;
                            a36 a36VarQ = p9q.Q(d26Var, context2, z, z2, false, 8);
                            Context context3 = context2;
                            boolean z3 = z;
                            boolean z4 = z2;
                            if (a36VarQ == null) {
                                owmVar = owmVar2;
                                s16Var = null;
                            } else {
                                owmVar = owmVar2;
                                s16Var = new s16(d26Var.getConnection().getUser().getRemoteId(), a36VarQ, new jv1(2, (w56) vhiVar.d, w56.class, "executeSuggestionConnectionUpdate", "executeSuggestionConnectionUpdate(Lcom/qazaqtour/qazaqtour/community/connections/model/ConnectionActionDetails;Lcom/qazaqtour/qazaqtour/util/analytics/AnalyticsEnumerations$CommunityConnectActionLocationValues;)V", 0, (byte) 12), (ft4) vhiVar.f, l8iVar, (wic) vhiVar.g, r24 == true ? 1 : 0, owmVar, 128);
                            }
                            l8i l8iVar2 = l8iVar;
                            if (s16Var != null) {
                                arrayList.add(s16Var);
                            }
                            l8iVar = l8iVar2;
                            context2 = context3;
                            z = z3;
                            z2 = z4;
                            owmVar2 = owmVar;
                            r14 = i2;
                        } else {
                            Context context4 = context2;
                            l8i l8iVar3 = l8iVar;
                            if (!arrayList.isEmpty() && i != n56Var.b.size()) {
                                String string6 = context4.getString(R.string.view_all_with_count, Integer.valueOf(i));
                                string6.getClass();
                                arrayList = CollectionsKt.t0(arrayList, new aj20(string6, function3, l8iVar3));
                            }
                        }
                    }
                } else if (qyiVar instanceof nyi) {
                    arrayList = new ArrayList(8);
                    for (int i3 = 0; i3 < 8; i3++) {
                        arrayList.add(new b36(i3, r14));
                    }
                } else {
                    arrayList = y9a.b;
                }
                return !((Collection) arrayList).isEmpty() ? CollectionsKt.s0(a.c(x36Var), (Iterable) arrayList) : arrayList;
            case 7:
                final lh6 lh6Var = (lh6) obj5;
                l8i l8iVar4 = lh6Var.a;
                Context context5 = (Context) obj2;
                final re6 re6Var = (re6) obj4;
                final qzi qziVar = (qzi) obj3;
                Throwable th = (Throwable) obj;
                th.getClass();
                gv10 gv10Var = lh6Var.b;
                if (th instanceof mh6) {
                    mh6 mh6Var = (mh6) th;
                    qzi qziVar2 = mh6Var.c;
                    final boolean z5 = mh6Var.b;
                    if (qziVar2 == null) {
                        return null;
                    }
                    if (qziVar2 instanceof yyi) {
                        if (z5) {
                            string3 = context5.getString(R.string.saved_activities_null_title);
                        } else {
                            if (z5) {
                                k530.a();
                                return null;
                            }
                            string3 = context5.getString(R.string.saved_activities_null_title_third_party);
                        }
                        String str2 = string3;
                        str2.getClass();
                        if (z5) {
                            string4 = context5.getString(R.string.saved_activities_null_message);
                        } else {
                            if (z5) {
                                k530.a();
                                return null;
                            }
                            string4 = context5.getString(R.string.saved_activities_null_message_third_party);
                        }
                        String str3 = string4;
                        str3.getClass();
                        if (z5) {
                            string5 = context5.getString(R.string.saved_activities_null_cta);
                        } else if (z5) {
                            k530.a();
                            return null;
                        }
                        String str4 = string5;
                        str4.getClass();
                        pen penVar = new pen(R.drawable.illustration_denali_bear, str2, str3, str4, context5.getResources().getDimension(R.dimen.content_null_state_large_top_margin_profile), 0.0f, 80);
                        nen nenVar = new nen(new zqi(new Function0() { // from class: kh6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b10 = r14;
                                re6 re6Var2 = re6Var;
                                boolean z6 = z5;
                                lh6 lh6Var2 = lh6Var;
                                switch (b10) {
                                    case 0:
                                        lh6Var2.b.b(z6 ? if0.FirstPartyProfileActivities : if0.ThirdPartyProfileActivities, kf0.NoContent, gf0.ExploreTrails);
                                        re6Var2.N6(mm0.ProfileActivitiesNullState);
                                        break;
                                    default:
                                        lh6Var2.b.b(vzd.E(z6), kf0.NoContent, gf0.ExploreTrails);
                                        re6Var2.L();
                                        break;
                                }
                                return Unit.a;
                            }
                        }));
                        gv10Var.a(z5 ? if0.FirstPartyProfileActivities : if0.ThirdPartyProfileActivities, kf0.NoContent);
                        oenVar = new oen(l8iVar4, penVar, nenVar, UUID.randomUUID().getLeastSignificantBits());
                    } else {
                        if (!(qziVar2 instanceof czi)) {
                            return null;
                        }
                        if (z5) {
                            string = context5.getString(R.string.saved_completed_null_title);
                        } else {
                            if (z5) {
                                k530.a();
                                return null;
                            }
                            string = context5.getString(R.string.saved_completed_null_title_third_party);
                        }
                        String str5 = string;
                        str5.getClass();
                        if (z5) {
                            string2 = context5.getString(R.string.saved_completed_null_message);
                        } else {
                            if (z5) {
                                k530.a();
                                return null;
                            }
                            string2 = context5.getString(R.string.saved_completed_null_message_third_party);
                        }
                        String str6 = string2;
                        str6.getClass();
                        if (z5) {
                            string5 = context5.getString(R.string.explore_trails);
                        } else if (z5) {
                            k530.a();
                            return null;
                        }
                        String str7 = string5;
                        str7.getClass();
                        pen penVar2 = new pen(R.drawable.illustration_denali_flower, str5, str6, str7, context5.getResources().getDimension(R.dimen.content_null_state_large_top_margin_profile), 0.0f, 80);
                        nen nenVar2 = new nen(new zqi(new Function0() { // from class: kh6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b10 = b8;
                                re6 re6Var2 = re6Var;
                                boolean z6 = z5;
                                lh6 lh6Var2 = lh6Var;
                                switch (b10) {
                                    case 0:
                                        lh6Var2.b.b(z6 ? if0.FirstPartyProfileActivities : if0.ThirdPartyProfileActivities, kf0.NoContent, gf0.ExploreTrails);
                                        re6Var2.N6(mm0.ProfileActivitiesNullState);
                                        break;
                                    default:
                                        lh6Var2.b.b(vzd.E(z6), kf0.NoContent, gf0.ExploreTrails);
                                        re6Var2.L();
                                        break;
                                }
                                return Unit.a;
                            }
                        }));
                        gv10Var.a(vzd.E(z5), kf0.NoContent);
                        oenVar = new oen(l8iVar4, penVar2, nenVar2, UUID.randomUUID().getLeastSignificantBits());
                    }
                } else if (th instanceof nh6) {
                    String string7 = context5.getString(R.string.network_connection_required_title);
                    String strP = sh5.p(context5, R.string.network_connection_required_text, string7);
                    String string8 = context5.getString(R.string.retry);
                    string8.getClass();
                    pen penVar3 = new pen(R.drawable.illustration_denali_tent, string7, strP, string8, context5.getResources().getDimension(R.dimen.content_null_state_large_top_margin_profile), 0.0f, 80);
                    nen nenVar3 = new nen(new zqi(new Function0() { // from class: jh6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b10 = b8;
                            re6 re6Var2 = re6Var;
                            qzi qziVar3 = qziVar;
                            lh6 lh6Var2 = lh6Var;
                            switch (b10) {
                                case 0:
                                    lh6Var2.b.b(rzi.X(qziVar3), kf0.ServerError, gf0.Retry);
                                    re6Var2.Q6();
                                    break;
                                default:
                                    lh6Var2.b.b(rzi.X(qziVar3), kf0.NoService, gf0.Retry);
                                    re6Var2.Q6();
                                    break;
                            }
                            return Unit.a;
                        }
                    }));
                    gv10Var.a(rzi.X(qziVar), kf0.NoService);
                    oenVar = new oen(l8iVar4, penVar3, nenVar3, UUID.randomUUID().getLeastSignificantBits());
                } else {
                    String string9 = context5.getString(R.string.privacy_error_null_state_title);
                    String strP2 = sh5.p(context5, R.string.privacy_error_null_state_message, string9);
                    String string10 = context5.getString(R.string.retry);
                    string10.getClass();
                    pen penVar4 = new pen(R.drawable.illustration_denali_binoculars, string9, strP2, string10, context5.getResources().getDimension(R.dimen.content_null_state_large_top_margin_profile), 0.0f, 80);
                    nen nenVar4 = new nen(new zqi(new Function0() { // from class: jh6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b10 = r14;
                            re6 re6Var2 = re6Var;
                            qzi qziVar3 = qziVar;
                            lh6 lh6Var2 = lh6Var;
                            switch (b10) {
                                case 0:
                                    lh6Var2.b.b(rzi.X(qziVar3), kf0.ServerError, gf0.Retry);
                                    re6Var2.Q6();
                                    break;
                                default:
                                    lh6Var2.b.b(rzi.X(qziVar3), kf0.NoService, gf0.Retry);
                                    re6Var2.Q6();
                                    break;
                            }
                            return Unit.a;
                        }
                    }));
                    gv10Var.a(rzi.X(qziVar), kf0.ServerError);
                    oenVar = new oen(l8iVar4, penVar4, nenVar4, UUID.randomUUID().getLeastSignificantBits());
                }
                return oenVar;
            case 8:
                x5i x5iVar = (x5i) obj5;
                jmy jmyVar = (jmy) obj2;
                vly vlyVar = (vly) obj4;
                yeg yegVar = (yeg) obj3;
                if (x5iVar.c()) {
                    s39 s39Var = x5iVar.d;
                    dn6 dn6Var = x5iVar.v;
                    dn6 dn6Var2 = x5iVar.w;
                    els elsVar2 = new els();
                    qks qksVar = new qks(s39Var, dn6Var, elsVar2, (byte) 25);
                    wfq wfqVar = jmyVar.a;
                    wfqVar.g(vlyVar, yegVar, qksVar, dn6Var2);
                    pmy pmyVar = new pmy(jmyVar, wfqVar);
                    jmyVar.b.set(pmyVar);
                    elsVar2.b = pmyVar;
                    x5iVar.e = pmyVar;
                }
                return new j81((byte) 1);
            case 9:
                du6 du6Var = (du6) obj5;
                String str8 = (String) obj4;
                com.qazaqtour.invalid.localmunity.service.privacy.a aVar = (com.qazaqtour.invalid.localmunity.service.privacy.a) obj3;
                Pair pair = (Pair) obj;
                h220 h220Var = (h220) pair.b;
                fy10 fy10Var = (fy10) pair.c;
                ss6 ss6Var = du6Var.d;
                h220Var.getClass();
                aVar.getClass();
                fy10 fy10Var2 = h220Var.a;
                vei veiVarB = a.b();
                if (!Intrinsics.f(fy10Var2.getName(), (String) obj2)) {
                    veiVarB.add("name");
                }
                String description = fy10Var2.getDescription();
                if (!(description != null ? description : "").equals(str8)) {
                    veiVarB.add("description");
                }
                if (!Intrinsics.f(fy10Var2.getPrivacyLevel(), aVar)) {
                    veiVarB.add("privacy");
                }
                vei veiVarA = a.a(veiVarB);
                if (!veiVarA.isEmpty()) {
                    fy10 fy10Var3 = h220Var.a;
                    gk0 gk0Var = gk0.ListDetailOverflow;
                    Long lValueOf = Long.valueOf(h220Var.b.size());
                    String strValueOf = String.valueOf(fy10Var3.getRemoteId());
                    fy10.b type = fy10Var3.getType();
                    int i4 = type == null ? -1 : rs6.a[type.ordinal()];
                    if (i4 == -1) {
                        ak0Var = ak0.Unknown;
                    } else if (i4 == 1) {
                        ak0Var = ak0.Favorites;
                    } else {
                        if (i4 != 2) {
                            k530.a();
                            return null;
                        }
                        ak0Var = ak0.Custom;
                    }
                    mgiVar = new mgi(gk0Var, veiVarA, lValueOf, strValueOf, ak0Var, Boolean.valueOf(fy10Var3.getOwnerId() == ss6Var.b.k.p()), String.valueOf(fy10Var3.getOwnerId()));
                }
                if (mgiVar != null) {
                    ss6Var.a(mgiVar);
                }
                hpr hprVar = du6Var.n;
                xt6 xt6Var = du6Var.g;
                ListId listId = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                xt6Var.getClass();
                hprVar.g(new ifi(listId));
                du6Var.i.s(p2y.ListUpdated);
                return Unit.a;
            case 10:
                final mu6 mu6Var = (mu6) obj5;
                final ku6 ku6Var = (ku6) obj2;
                final String str9 = (String) obj4;
                final String str10 = (String) obj3;
                ((Unit) obj).getClass();
                y.a("CreateNewMapDownload", "no existing: null, saving new");
                return new ank(new bnk(new Callable() { // from class: iu6
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ku6 ku6Var2 = ku6Var;
                        rie rieVarA = ku6Var2.a();
                        if (rieVarA == null) {
                            k530.l("Attempting to download map without bounds");
                            return null;
                        }
                        long jC = ku6Var2.c();
                        int databaseValue = r0k.MAPBOX.getDatabaseValue();
                        vie vieVar = rieVarA.a;
                        double d = vieVar.b;
                        double d2 = vieVar.c;
                        vie vieVar2 = rieVarA.d;
                        double d3 = vieVar2.b;
                        double d4 = vieVar2.c;
                        Long lValueOf2 = Long.valueOf(ku6Var2.b());
                        kx50 kx50Var = mu6Var.c;
                        String str11 = str9;
                        return new s0k(0L, jC, str11, 0, databaseValue, d, d2, d3, d4, str10, 0, lValueOf2, kx50Var.d(str11));
                    }
                }), new au6(new z64(mu6Var, (byte) 17), b7), (byte) 0);
            case 11:
                Set set = (Set) obj5;
                Object obj7 = this.d;
                set.add(obj7);
                return new d61(set, obj7, (Set) obj4, (uhl) obj3, (byte) 1);
            case 12:
                fdk fdkVar = (fdk) obj;
                fdkVar.getClass();
                v1k v1kVar = (v1k) ((ftg) obj5).d;
                String layerUid = ((y50) obj2).getLayerUid();
                String string11 = UUID.randomUUID().toString();
                string11.getClass();
                return v1kVar.f0(fdkVar, layerUid, string11, (olw) obj4, (cx0) obj3);
            case 13:
                ftg ftgVar = (ftg) obj5;
                MapIdentifier mapIdentifier = (MapIdentifier) obj2;
                l8i l8iVar5 = (l8i) obj3;
                s0k s0kVar = (s0k) obj;
                boolean z6 = ((olw) obj4) != null;
                y.a("DownloadDefaultLayerUseCase", "Started download for " + s0kVar + ", mapIdentifier: " + mapIdentifier);
                if (mapIdentifier != null && (trailRemoteId = mapIdentifier.getTrailRemoteId()) != null) {
                    Continuation continuation = null;
                    ln1.f0(szr.x(l8iVar5), null, null, new pa1(ftgVar, trailRemoteId.longValue(), continuation, (byte) 8), 3);
                    ln1.f0(vbh.B(l8iVar5.getLifecycle()), null, null, new bm9(mapIdentifier, ftgVar, continuation, r14), 3);
                    if (!z6) {
                        ln1.f0(vbh.B(l8iVar5.getLifecycle()), null, null, new bm9(mapIdentifier, ftgVar, continuation, b8), 3);
                    }
                }
                return Unit.a;
            case 14:
                return EmbeddedServerKt.embeddedServer$lambda$2((to6) obj5, (CoroutineContext) obj2, (List) obj4, (Function1) obj3, (ServerConfigBuilder) obj);
            case 15:
                dol dolVar = (dol) obj2;
                vnl vnlVar2 = (vnl) obj;
                vnlVar2.getClass();
                gh5 gh5Var2 = new gh5(true, 987038504, new fr((b7b) obj5, dolVar, b7));
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                y9a y9aVar2 = y9a.b;
                uos uosVar2 = tos.a;
                uq50.s(vnlVar2, uosVar2.b(s6b.class), aaaVar2, y9aVar2, null, null, null, null, gh5Var2);
                uq50.s(vnlVar2, uosVar2.b(o6b.class), aaaVar2, y9aVar2, null, null, null, null, new gh5(true, -1870733039, new fr(dolVar, (ix7) obj4, b5)));
                uq50.s(vnlVar2, uosVar2.b(r6b.class), aaaVar2, y9aVar2, null, null, null, null, new gh5(true, -1988369808, new fr(dolVar, (jx7) obj3, (byte) 6)));
                return Unit.a;
            case 16:
                c7b c7bVar = (c7b) obj5;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                List list2 = c7bVar.a;
                m0iVar2.f(list2.size(), new z5(new l07((byte) 15), list2, (byte) 10), new sk(list2, (byte) 12), new gh5(true, 2039820996, new z6b(list2, (to6) obj2, (vhi) obj4, (Function1) obj3, c7bVar, (byte) 0)));
                return Unit.a;
            case 17:
                ov9 ov9Var = (ov9) obj2;
                qoc qocVar = (qoc) obj4;
                String str11 = (String) obj3;
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                lvp lvpVar = (lvp) pair2.b;
                Map map = (Map) pair2.c;
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = Intrinsics.f((Boolean) obj5, bool) ? bool : null;
                coc cocVar = (coc) ov9Var.b;
                long jP = ((hm2) ov9Var.d).k.p();
                String remoteId = qocVar.getRemoteId();
                Location location = (Location) yg8.i0(lvpVar);
                Double dValueOf = location != null ? Double.valueOf(location.getLatitude()) : null;
                Location location2 = (Location) yg8.i0(lvpVar);
                return coc.getFeed$default(cocVar, jP, remoteId, 0, dValueOf, location2 != null ? Double.valueOf(location2.getLongitude()) : null, str11, map, bool2, 4, null);
            case 18:
                dol dolVar2 = (dol) obj5;
                Function1 function4 = (Function1) obj2;
                i8e i8eVar = (i8e) obj4;
                u7e u7eVar = (u7e) obj3;
                gqf gqfVar = (gqf) obj;
                gqfVar.getClass();
                String strF = gqfVar.f();
                if (strF != null) {
                    function4.invoke(new l7e(strF, i8eVar));
                    u7eVar.getClass();
                    u7eVar.a = strF;
                }
                String strC = gqfVar.c();
                strC.getClass();
                String strEncode = URLEncoder.encode(strC, Charsets.UTF_8.name());
                strEncode.getClass();
                dol.d(dolVar2, c.q("section_photos_destination?SectionphotoCursorArg={SectionphotoCursorArg}", "{SectionphotoCursorArg}", strEncode, false), null, 6);
                return Unit.a;
            case 19:
                gkg gkgVar = (gkg) obj2;
                bls blsVar = (bls) obj4;
                to6 to6Var = (to6) obj3;
                long jLongValue = ((Long) obj).longValue();
                w5x w5xVar = (w5x) ((uhl) obj5).getValue();
                long jLongValue2 = w5xVar != null ? ((Number) w5xVar.getValue()).longValue() : jLongValue;
                long j = gkgVar.c;
                cil cilVar = gkgVar.a;
                if (j == Long.MIN_VALUE || blsVar.b != cn3.S(to6Var.getCoroutineContext())) {
                    gkgVar.c = jLongValue;
                    Object[] objArr = cilVar.b;
                    int i5 = cilVar.d;
                    for (int i6 = 0; i6 < i5; i6++) {
                        ((ekg) objArr[i6]).h = true;
                    }
                    blsVar.b = cn3.S(to6Var.getCoroutineContext());
                }
                float f = blsVar.b;
                if (f == 0.0f) {
                    Object[] objArr2 = cilVar.b;
                    int i7 = cilVar.d;
                    for (int i8 = 0; i8 < i7; i8++) {
                        ekg ekgVar = (ekg) objArr2[i8];
                        ((nqw) ekgVar.e).setValue(ekgVar.f.c);
                        ekgVar.h = true;
                    }
                } else {
                    long j2 = (long) ((jLongValue2 - gkgVar.c) / f);
                    Object[] objArr3 = cilVar.b;
                    int i9 = cilVar.d;
                    boolean z7 = true;
                    for (int i10 = 0; i10 < i9; i10++) {
                        ekg ekgVar2 = (ekg) objArr3[i10];
                        boolean zD = ekgVar2.g;
                        if (!zD) {
                            ((nqw) ekgVar2.j.b).setValue(Boolean.FALSE);
                            if (ekgVar2.h) {
                                ekgVar2.h = false;
                                ekgVar2.i = j2;
                            }
                            long j3 = j2 - ekgVar2.i;
                            ((nqw) ekgVar2.e).setValue(ekgVar2.f.g(j3));
                            zD = ekgVar2.f.d(j3);
                            ekgVar2.g = zD;
                        }
                        if (!zD) {
                            z7 = false;
                        }
                    }
                    ((nqw) gkgVar.d).setValue(Boolean.valueOf(!z7));
                }
                return Unit.a;
            case 20:
                kpf kpfVar = (kpf) obj5;
                prg prgVar = (prg) obj2;
                pog pogVar = (pog) obj4;
                e1i e1iVar = (e1i) obj3;
                m0i m0iVar3 = (m0i) obj;
                m0iVar3.getClass();
                if (kpfVar != null) {
                    m0i.e(m0iVar3, prgVar.a, null, new gh5(true, 1498537416, new pk(kpfVar, pogVar, e1iVar, (byte) 28)), 2);
                }
                srg srgVar = prgVar.o;
                Iterable iterableS0 = prgVar.d;
                srgVar.getClass();
                pogVar.getClass();
                if (srgVar instanceof qrg) {
                    iterableS0 = CollectionsKt.s0(a.c(new lqg(((qrg) srgVar).a)), iterableS0);
                }
                int i11 = 0;
                for (Object obj8 : iterableS0) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        iz4.p();
                        throw null;
                    }
                    nqg nqgVar = (nqg) obj8;
                    if (nqgVar instanceof eqg) {
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, new gh5(true, -1965110817, new sbe((eqg) nqgVar, pogVar, b7)), 2);
                    } else if (Intrinsics.f(nqgVar, fqg.a)) {
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, c5q.c, 2);
                    } else if (nqgVar instanceof iqg) {
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, new gh5(true, 1777028823, new pqg((iqg) nqgVar, (byte) r14)), 2);
                    } else if (nqgVar instanceof mqg) {
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, new gh5(true, -305522536, new sbe((mqg) nqgVar, pogVar, b5)), 2);
                    } else if (nqgVar instanceof hqg) {
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, new gh5(true, 1906893401, new pqg((hqg) nqgVar, b8)), 2);
                    } else if (nqgVar instanceof jqg) {
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, new gh5(true, -175657958, new pqg((jqg) nqgVar, b6)), 2);
                    } else if (nqgVar instanceof lqg) {
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, new gh5(true, 2036757979, new pqg(nqgVar, (byte) 3)), 2);
                    } else {
                        if (!(nqgVar instanceof kqg)) {
                            k530.a();
                            return null;
                        }
                        m0i.e(m0iVar3, cb60.H(i11, nqgVar), null, new gh5(true, -45793380, new uu1((kqg) nqgVar, (byte) 29)), 2);
                    }
                    i11 = i12;
                }
                m0i.e(m0iVar3, "Footer", null, c5q.b, 2);
                return Unit.a;
            case 21:
                List list3 = (List) obj5;
                cls clsVar = (cls) obj2;
                List list4 = (List) obj4;
                pwh pwhVar = (pwh) obj3;
                w0r w0rVar = (w0r) obj;
                chx chxVar = w0rVar.e;
                int iA = chxVar != null ? chxVar.a() : 0;
                int iB = 0;
                for (int i13 = 0; i13 < iA; i13++) {
                    lbo lboVar = pwhVar.q;
                    lbo lboVar2 = lbo.Vertical;
                    chx chxVar2 = w0rVar.e;
                    iB += (int) (lboVar == lboVar2 ? (chxVar2 != null ? chxVar2.b(i13) : 0L) & 4294967295L : (chxVar2 != null ? chxVar2.b(i13) : 0L) >> 32);
                }
                if (list3 != null) {
                    list3.add(Integer.valueOf(iB));
                }
                if (clsVar.b != list4.size()) {
                    clsVar.b++;
                }
                return Unit.a;
            case 22:
                zzh zzhVar = (zzh) obj5;
                zzhVar.c = new rc2((izh) obj2, (ehx) obj4, (x0r) obj3);
                return new ik(zzhVar, HttpConstants.CR);
            case 23:
                return a(obj);
            case 24:
                skd skdVar = (skd) obj5;
                tuc tucVar = (tuc) obj2;
                ttg ttgVar = (ttg) obj;
                ttgVar.getClass();
                return new ihj((xp30) tucVar.b, (afj) skdVar.b, (pl40) obj4, (euw) obj3, ttgVar, (hat) skdVar.d, (ad2) skdVar.c, (fv5) tucVar.c, ((mhj) ((api) skdVar.e).c).f);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return b(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return c(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return e(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return f(obj);
            default:
                sfk sfkVar = (sfk) obj2;
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                return new bfw(sfkVar.u.getMaps(new EndpointGetMaps.IdArrayDeepRequest((List) obj5, bool3.booleanValue())).E(tvu.b).w(tvu.c).r(MapCollectionResponse.NONE), new api(new voi(sfkVar, (els) obj4, (List) obj3, b4), b3), b8);
        }
    }

    public /* synthetic */ ai(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ai(oz5 oz5Var, nz5 nz5Var, dol dolVar, Function0 function0) {
        this.b = (byte) 5;
        this.c = oz5Var;
        this.d = nz5Var;
        this.f = dolVar;
        this.e = function0;
    }
}
