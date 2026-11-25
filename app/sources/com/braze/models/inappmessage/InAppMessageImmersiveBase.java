package com.braze.models.inappmessage;

import android.graphics.Color;
import bo.p000app.a3;
import bo.p000app.d3;
import bo.p000app.j;
import bo.p000app.v0;
import bo.p000app.w1;
import bo.p000app.y1;
import com.braze.enums.inappmessage.ImageStyle;
import com.braze.enums.inappmessage.TextAlign;
import com.braze.support.BrazeLogger;
import defpackage.ixr;
import defpackage.iz4;
import defpackage.k530;
import defpackage.p1d;
import defpackage.unh;
import defpackage.wo00;
import defpackage.x9a;
import defpackage.y9a;
import defpackage.zlv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u001c\b'\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001FB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bBI\b\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0007\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\r\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0011\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010&¨\u0006G"}, d2 = {"Lcom/braze/models/inappmessage/InAppMessageImmersiveBase;", "Lcom/braze/models/inappmessage/InAppMessageWithImageBase;", "Lcom/braze/models/inappmessage/IInAppMessageImmersive;", "Lorg/json/JSONObject;", "jsonObject", "Lbo/app/y1;", "brazeManager", "<init>", "(Lorg/json/JSONObject;Lbo/app/y1;)V", "", "header", "", "headerTextColor", "closeButtonColor", "Lcom/braze/enums/inappmessage/ImageStyle;", "imageStyle", "Lcom/braze/enums/inappmessage/TextAlign;", "headerTextAlign", "messageTextAlign", "(Lorg/json/JSONObject;Lbo/app/y1;Ljava/lang/String;IILcom/braze/enums/inappmessage/ImageStyle;Lcom/braze/enums/inappmessage/TextAlign;Lcom/braze/enums/inappmessage/TextAlign;)V", "Lcom/braze/models/inappmessage/MessageButton;", "messageButton", "", "logButtonClick", "(Lcom/braze/models/inappmessage/MessageButton;)Z", "", "onAfterClosed", "()V", "enableDarkTheme", "forJsonPut", "()Lorg/json/JSONObject;", "I", "getHeaderTextColor", "()I", "setHeaderTextColor", "(I)V", "getCloseButtonColor", "setCloseButtonColor", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "setHeader", "(Ljava/lang/String;)V", "", "messageButtons", "Ljava/util/List;", "getMessageButtons", "()Ljava/util/List;", "setMessageButtons", "(Ljava/util/List;)V", "Lcom/braze/enums/inappmessage/ImageStyle;", "getImageStyle", "()Lcom/braze/enums/inappmessage/ImageStyle;", "setImageStyle", "(Lcom/braze/enums/inappmessage/ImageStyle;)V", "frameColor", "Ljava/lang/Integer;", "getFrameColor", "()Ljava/lang/Integer;", "setFrameColor", "(Ljava/lang/Integer;)V", "Lcom/braze/enums/inappmessage/TextAlign;", "getHeaderTextAlign", "()Lcom/braze/enums/inappmessage/TextAlign;", "setHeaderTextAlign", "(Lcom/braze/enums/inappmessage/TextAlign;)V", "wasButtonClickLogged", "Z", "buttonIdClicked", "Companion", "a", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public abstract class InAppMessageImmersiveBase extends InAppMessageWithImageBase implements IInAppMessageImmersive {
    private String buttonIdClicked;
    private int closeButtonColor;
    private Integer frameColor;
    private String header;
    private TextAlign headerTextAlign;
    private int headerTextColor;
    private ImageStyle imageStyle;
    private List<? extends MessageButton> messageButtons;
    private boolean wasButtonClickLogged;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class b extends unh implements Function0<String> {
        public static final b b = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Cannot apply dark theme with a null themes wrapper";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class c extends unh implements Function0<String> {
        public static final c b = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Trigger id not found (this is expected for test sends). Not logging button click.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class d extends unh implements Function0<String> {
        public static final d b = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Button click already logged for this message. Ignoring.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class e extends unh implements Function0<String> {
        public static final e b = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Cannot log a button click because the BrazeManager is null.";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "", "a", "(I)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0})
    public static final class f extends unh implements Function1<Integer, Boolean> {
        final /* synthetic */ JSONArray b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(JSONArray jSONArray) {
            super(1);
            this.b = jSONArray;
        }

        public final Boolean a(int i) {
            return Boolean.valueOf(this.b.opt(i) instanceof JSONObject);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "it", "a", "(I)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0})
    public static final class g extends unh implements Function1<Integer, JSONObject> {
        final /* synthetic */ JSONArray b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(JSONArray jSONArray) {
            super(1);
            this.b = jSONArray;
        }

        public final JSONObject a(int i) throws JSONException {
            Object obj = this.b.get(i);
            if (obj != null) {
                return (JSONObject) obj;
            }
            k530.j("null cannot be cast to non-null type org.json.JSONObject");
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0078 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:11:0x005b, B:13:0x0078, B:16:0x0088, B:17:0x008d), top: B:46:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00af A[Catch: Exception -> 0x00be, TryCatch #0 {Exception -> 0x00be, blocks: (B:19:0x0092, B:21:0x00af, B:25:0x00c2, B:26:0x00c7), top: B:44:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x0113  */
    /* JADX WARN: Code duplicated, block: B:36:0x0117 A[LOOP:3: B:32:0x010d->B:36:0x0117, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x012b A[SYNTHETIC] */
    /* JADX WARN: Illegal instructions before constructor call */
    public InAppMessageImmersiveBase(JSONObject jSONObject, y1 y1Var) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayB;
        ArrayList arrayList;
        Iterator wo00Var;
        int i;
        String upperCase;
        TextAlign[] textAlignArrValues;
        int length;
        int i2;
        TextAlign textAlign;
        String upperCase2;
        TextAlign[] textAlignArrValues2;
        int length2;
        int i3;
        TextAlign textAlign2;
        ImageStyle imageStyle;
        jSONObject.getClass();
        y1Var.getClass();
        String strOptString = jSONObject.optString("header");
        strOptString.getClass();
        int iOptInt = jSONObject.optInt("header_text_color");
        int iOptInt2 = jSONObject.optInt("close_btn_color");
        ImageStyle imageStyle2 = ImageStyle.TOP;
        int i4 = 0;
        try {
            try {
                try {
                    v0 v0Var = v0.a;
                    String string = jSONObject.getString("image_style");
                    string.getClass();
                    Locale locale = Locale.US;
                    locale.getClass();
                    String upperCase3 = string.toUpperCase(locale);
                    upperCase3.getClass();
                    ImageStyle[] imageStyleArrValues = ImageStyle.values();
                    int length3 = imageStyleArrValues.length;
                    int i5 = 0;
                    do {
                        if (i5 >= length3) {
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        imageStyle = imageStyleArrValues[i5];
                        i5++;
                        TextAlign textAlign3 = TextAlign.CENTER;
                        v0 v0Var2 = v0.a;
                        String string2 = jSONObject.getString("text_align_header");
                        string2.getClass();
                        Locale locale2 = Locale.US;
                        locale2.getClass();
                        upperCase2 = string2.toUpperCase(locale2);
                        upperCase2.getClass();
                        textAlignArrValues2 = TextAlign.values();
                        length2 = textAlignArrValues2.length;
                        i3 = 0;
                        do {
                            if (i3 < length2) {
                                throw new NoSuchElementException("Array contains no element matching the predicate.");
                            }
                            textAlign2 = textAlignArrValues2[i3];
                            i3++;
                            TextAlign textAlign4 = TextAlign.CENTER;
                            v0 v0Var3 = v0.a;
                            String string3 = jSONObject.getString("text_align_message");
                            string3.getClass();
                            Locale locale3 = Locale.US;
                            locale3.getClass();
                            upperCase = string3.toUpperCase(locale3);
                            upperCase.getClass();
                            textAlignArrValues = TextAlign.values();
                            length = textAlignArrValues.length;
                            i2 = 0;
                            do {
                                if (i2 < length) {
                                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                                }
                                textAlign = textAlignArrValues[i2];
                                i2++;
                                this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign3, textAlign4);
                                jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
                                jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
                                arrayList = new ArrayList();
                                if (jSONArrayOptJSONArray == null) {
                                    y9a.b.getClass();
                                    wo00Var = x9a.b;
                                } else {
                                    wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
                                }
                                wo00Var.getClass();
                                while (wo00Var.hasNext()) {
                                    i = i4 + 1;
                                    if (i4 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
                                    i4 = i;
                                }
                                setMessageButtons(arrayList);
                            } while (!Intrinsics.f(textAlign.name(), upperCase));
                            textAlign4 = textAlign;
                            this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign3, textAlign4);
                            jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
                            jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
                            arrayList = new ArrayList();
                            if (jSONArrayOptJSONArray == null) {
                                y9a.b.getClass();
                                wo00Var = x9a.b;
                            } else {
                                wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
                            }
                            wo00Var.getClass();
                            while (wo00Var.hasNext()) {
                                i = i4 + 1;
                                if (i4 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
                                i4 = i;
                            }
                            setMessageButtons(arrayList);
                        } while (!Intrinsics.f(textAlign2.name(), upperCase2));
                        textAlign3 = textAlign2;
                        TextAlign textAlign5 = TextAlign.CENTER;
                        v0 v0Var4 = v0.a;
                        String string4 = jSONObject.getString("text_align_message");
                        string4.getClass();
                        Locale locale4 = Locale.US;
                        locale4.getClass();
                        upperCase = string4.toUpperCase(locale4);
                        upperCase.getClass();
                        textAlignArrValues = TextAlign.values();
                        length = textAlignArrValues.length;
                        i2 = 0;
                        do {
                            if (i2 < length) {
                                throw new NoSuchElementException("Array contains no element matching the predicate.");
                            }
                            textAlign = textAlignArrValues[i2];
                            i2++;
                            this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign3, textAlign5);
                            jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
                            jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
                            arrayList = new ArrayList();
                            if (jSONArrayOptJSONArray == null) {
                                y9a.b.getClass();
                                wo00Var = x9a.b;
                            } else {
                                wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
                            }
                            wo00Var.getClass();
                            while (wo00Var.hasNext()) {
                                i = i4 + 1;
                                if (i4 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
                                i4 = i;
                            }
                            setMessageButtons(arrayList);
                        } while (!Intrinsics.f(textAlign.name(), upperCase));
                        textAlign5 = textAlign;
                        this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign3, textAlign5);
                        jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
                        jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
                        arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray == null) {
                            y9a.b.getClass();
                            wo00Var = x9a.b;
                        } else {
                            wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
                        }
                        wo00Var.getClass();
                        while (wo00Var.hasNext()) {
                            i = i4 + 1;
                            if (i4 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
                            i4 = i;
                        }
                        setMessageButtons(arrayList);
                    } while (!Intrinsics.f(imageStyle.name(), upperCase3));
                    imageStyle2 = imageStyle;
                } catch (Exception unused) {
                }
                v0 v0Var5 = v0.a;
                String string5 = jSONObject.getString("text_align_header");
                string5.getClass();
                Locale locale5 = Locale.US;
                locale5.getClass();
                upperCase2 = string5.toUpperCase(locale5);
                upperCase2.getClass();
                textAlignArrValues2 = TextAlign.values();
                length2 = textAlignArrValues2.length;
                i3 = 0;
                do {
                    if (i3 < length2) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    textAlign2 = textAlignArrValues2[i3];
                    i3++;
                    TextAlign textAlign6 = TextAlign.CENTER;
                    v0 v0Var6 = v0.a;
                    String string6 = jSONObject.getString("text_align_message");
                    string6.getClass();
                    Locale locale6 = Locale.US;
                    locale6.getClass();
                    upperCase = string6.toUpperCase(locale6);
                    upperCase.getClass();
                    textAlignArrValues = TextAlign.values();
                    length = textAlignArrValues.length;
                    i2 = 0;
                    do {
                        if (i2 < length) {
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        textAlign = textAlignArrValues[i2];
                        i2++;
                        this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign3, textAlign6);
                        jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
                        jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
                        arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray == null) {
                            y9a.b.getClass();
                            wo00Var = x9a.b;
                        } else {
                            wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
                        }
                        wo00Var.getClass();
                        while (wo00Var.hasNext()) {
                            i = i4 + 1;
                            if (i4 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
                            i4 = i;
                        }
                        setMessageButtons(arrayList);
                    } while (!Intrinsics.f(textAlign.name(), upperCase));
                    textAlign6 = textAlign;
                    this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign3, textAlign6);
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
                    jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
                    arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray == null) {
                        y9a.b.getClass();
                        wo00Var = x9a.b;
                    } else {
                        wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
                    }
                    wo00Var.getClass();
                    while (wo00Var.hasNext()) {
                        i = i4 + 1;
                        if (i4 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
                        i4 = i;
                    }
                    setMessageButtons(arrayList);
                } while (!Intrinsics.f(textAlign2.name(), upperCase2));
                textAlign3 = textAlign2;
            } catch (Exception unused2) {
            }
            v0 v0Var7 = v0.a;
            String string7 = jSONObject.getString("text_align_message");
            string7.getClass();
            Locale locale7 = Locale.US;
            locale7.getClass();
            upperCase = string7.toUpperCase(locale7);
            upperCase.getClass();
            textAlignArrValues = TextAlign.values();
            length = textAlignArrValues.length;
            i2 = 0;
            do {
                if (i2 < length) {
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                textAlign = textAlignArrValues[i2];
                i2++;
                this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign3, textAlign6);
                jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
                jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
                arrayList = new ArrayList();
                if (jSONArrayOptJSONArray == null) {
                    y9a.b.getClass();
                    wo00Var = x9a.b;
                } else {
                    wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
                }
                wo00Var.getClass();
                while (wo00Var.hasNext()) {
                    i = i4 + 1;
                    if (i4 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
                    i4 = i;
                }
                setMessageButtons(arrayList);
            } while (!Intrinsics.f(textAlign.name(), upperCase));
            textAlign6 = textAlign;
        } catch (Exception unused3) {
        }
        TextAlign textAlign7 = TextAlign.CENTER;
        TextAlign textAlign8 = TextAlign.CENTER;
        this(jSONObject, y1Var, strOptString, iOptInt, iOptInt2, imageStyle2, textAlign7, textAlign8);
        jSONArrayOptJSONArray = jSONObject.optJSONArray("btns");
        jSONArrayB = bo.p000app.JSONObject.b(jSONObject);
        arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null) {
            y9a.b.getClass();
            wo00Var = x9a.b;
        } else {
            wo00Var = new wo00(zlv.o(new p1d(CollectionsKt.J(ixr.l(0, jSONArrayOptJSONArray.length())), true, new f(jSONArrayOptJSONArray)), new g(jSONArrayOptJSONArray)));
        }
        wo00Var.getClass();
        while (wo00Var.hasNext()) {
            i = i4 + 1;
            if (i4 >= 0) {
                iz4.p();
                throw null;
            }
            arrayList.add(new MessageButton((JSONObject) wo00Var.next(), jSONArrayB.optJSONObject(i4)));
            i4 = i;
        }
        setMessageButtons(arrayList);
    }

    @Override // com.braze.models.inappmessage.InAppMessageBase, com.braze.models.inappmessage.IInAppMessageThemeable
    public void enableDarkTheme() {
        super.enableDarkTheme();
        d3 inAppMessageDarkThemeWrapper = getInAppMessageDarkThemeWrapper();
        if (inAppMessageDarkThemeWrapper == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
            return;
        }
        if (inAppMessageDarkThemeWrapper.getG() != null) {
            setFrameColor(inAppMessageDarkThemeWrapper.getG());
        }
        if (inAppMessageDarkThemeWrapper.getC() != null) {
            setCloseButtonColor(inAppMessageDarkThemeWrapper.getC().intValue());
        }
        if (inAppMessageDarkThemeWrapper.getF() != null) {
            setHeaderTextColor(inAppMessageDarkThemeWrapper.getF().intValue());
        }
        Iterator<MessageButton> it = getMessageButtons().iterator();
        while (it.hasNext()) {
            it.next().enableDarkTheme();
        }
    }

    @Override // com.braze.models.inappmessage.InAppMessageWithImageBase, com.braze.models.inappmessage.InAppMessageBase, com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public JSONObject getJsonObject() {
        JSONObject jsonObject = getJsonObject();
        if (jsonObject != null) {
            return jsonObject;
        }
        JSONObject jsonObject2 = super.getJsonObject();
        try {
            jsonObject2.putOpt("header", getHeader());
            jsonObject2.put("header_text_color", getHeaderTextColor());
            jsonObject2.put("close_btn_color", getCloseButtonColor());
            jsonObject2.putOpt("image_style", getImageStyle().toString());
            jsonObject2.putOpt("text_align_header", getHeaderTextAlign().toString());
            Integer frameColor = getFrameColor();
            if (frameColor != null) {
                jsonObject2.put("frame_color", frameColor.intValue());
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<MessageButton> it = getMessageButtons().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().getJsonObject());
            }
            jsonObject2.put("btns", jSONArray);
        } catch (JSONException unused) {
        }
        return jsonObject2;
    }

    public int getCloseButtonColor() {
        return this.closeButtonColor;
    }

    public Integer getFrameColor() {
        return this.frameColor;
    }

    @Override // com.braze.models.inappmessage.IInAppMessageImmersive
    public String getHeader() {
        return this.header;
    }

    public TextAlign getHeaderTextAlign() {
        return this.headerTextAlign;
    }

    public int getHeaderTextColor() {
        return this.headerTextColor;
    }

    @Override // com.braze.models.inappmessage.IInAppMessageImmersive
    public ImageStyle getImageStyle() {
        return this.imageStyle;
    }

    @Override // com.braze.models.inappmessage.IInAppMessageImmersive
    public List<MessageButton> getMessageButtons() {
        return this.messageButtons;
    }

    @Override // com.braze.models.inappmessage.IInAppMessageImmersive
    public boolean logButtonClick(MessageButton messageButton) {
        messageButton.getClass();
        y1 brazeManager = getBrazeManager();
        String triggerId = getTriggerId();
        if (triggerId == null || StringsKt.T(triggerId)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c.b, 3, (Object) null);
            return false;
        }
        if (this.wasButtonClickLogged) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, d.b, 2, (Object) null);
            return false;
        }
        if (brazeManager == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, e.b, 2, (Object) null);
            return false;
        }
        this.buttonIdClicked = messageButton.getStringId();
        w1 w1VarA = j.h.a(triggerId, messageButton);
        if (w1VarA != null) {
            brazeManager.a(w1VarA);
        }
        this.wasButtonClickLogged = true;
        return true;
    }

    @Override // com.braze.models.inappmessage.InAppMessageBase, com.braze.models.inappmessage.IInAppMessage
    public void onAfterClosed() {
        String triggerId;
        String str;
        super.onAfterClosed();
        y1 brazeManager = getBrazeManager();
        if (!this.wasButtonClickLogged || (triggerId = getTriggerId()) == null || StringsKt.T(triggerId) || (str = this.buttonIdClicked) == null || StringsKt.T(str) || brazeManager == null) {
            return;
        }
        brazeManager.a(new a3(getTriggerId(), this.buttonIdClicked));
    }

    public void setCloseButtonColor(int i) {
        this.closeButtonColor = i;
    }

    public void setFrameColor(Integer num) {
        this.frameColor = num;
    }

    public void setHeader(String str) {
        this.header = str;
    }

    public void setHeaderTextAlign(TextAlign textAlign) {
        textAlign.getClass();
        this.headerTextAlign = textAlign;
    }

    public void setHeaderTextColor(int i) {
        this.headerTextColor = i;
    }

    public void setImageStyle(ImageStyle imageStyle) {
        imageStyle.getClass();
        this.imageStyle = imageStyle;
    }

    public void setMessageButtons(List<? extends MessageButton> list) {
        list.getClass();
        this.messageButtons = list;
    }

    private InAppMessageImmersiveBase(JSONObject jSONObject, y1 y1Var, String str, int i, int i2, ImageStyle imageStyle, TextAlign textAlign, TextAlign textAlign2) {
        super(jSONObject, y1Var);
        this.headerTextColor = Color.parseColor("#333333");
        this.closeButtonColor = Color.parseColor("#9B9B9B");
        this.messageButtons = y9a.b;
        this.imageStyle = ImageStyle.TOP;
        this.headerTextAlign = TextAlign.CENTER;
        setHeader(str);
        setHeaderTextColor(i);
        setCloseButtonColor(i2);
        if (jSONObject.has("frame_color")) {
            setFrameColor(Integer.valueOf(jSONObject.optInt("frame_color")));
        }
        setImageStyle(imageStyle);
        setHeaderTextAlign(textAlign);
        setMessageTextAlign(textAlign2);
    }
}
