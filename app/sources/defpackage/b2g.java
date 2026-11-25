package defpackage;

import ch.qos.logback.core.joran.action.Action;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Charsets;
import kotlinx.html.A;
import kotlinx.html.ApiKt;
import kotlinx.html.BODY;
import kotlinx.html.CODE;
import kotlinx.html.FlowOrInteractiveOrPhrasingContent;
import kotlinx.html.FlowOrMetaDataContent;
import kotlinx.html.FlowOrMetaDataOrPhrasingContent;
import kotlinx.html.FlowOrPhrasingContent;
import kotlinx.html.H1;
import kotlinx.html.H2;
import kotlinx.html.HEAD;
import kotlinx.html.HTML;
import kotlinx.html.LI;
import kotlinx.html.META;
import kotlinx.html.MetaDataContent;
import kotlinx.html.STYLE;
import kotlinx.html.TABLE;
import kotlinx.html.TD;
import kotlinx.html.TH;
import kotlinx.html.TITLE;
import kotlinx.html.TR;
import kotlinx.html.Tag;
import kotlinx.html.TagConsumer;
import kotlinx.html.UL;
import kotlinx.html.consumers.Delayed_consumerKt;
import kotlinx.html.consumers.Finalize_consumerKt;
import kotlinx.html.stream.HTMLStreamBuilder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b2g {
    public static final void a(TagConsumer tagConsumer, oj8 oj8Var) {
        oj8Var.getClass();
        if (oj8Var.c().isEmpty() && oj8Var.getParameters().isEmpty() && oj8Var.b().isEmpty()) {
            return;
        }
        H1 h1 = (Tag) new H1(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tagConsumer);
        if (h1.getConsumer() != tagConsumer) {
            k530.l("Wrong exception");
            return;
        }
        h1.getConsumer().onTagStart(h1);
        h1.unaryPlus(oj8Var.getName());
        h1.getConsumer().onTagEnd(h1);
        tagConsumer.finalize();
        if (!oj8Var.getParameters().isEmpty()) {
            H2 h2 = (Tag) new H2(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tagConsumer);
            if (h2.getConsumer() != tagConsumer) {
                k530.l("Wrong exception");
                return;
            }
            h2.getConsumer().onTagStart(h2);
            h2.unaryPlus("Parameters");
            h2.getConsumer().onTagEnd(h2);
            tagConsumer.finalize();
            e(tagConsumer, oj8Var.getParameters());
        }
        if (!oj8Var.c().isEmpty()) {
            H2 h3 = (Tag) new H2(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tagConsumer);
            if (h3.getConsumer() != tagConsumer) {
                k530.l("Wrong exception");
                return;
            }
            h3.getConsumer().onTagStart(h3);
            h3.unaryPlus("Paths");
            h3.getConsumer().onTagEnd(h3);
            tagConsumer.finalize();
            d(tagConsumer, oj8Var.c());
        }
        if (oj8Var.b().isEmpty()) {
            return;
        }
        H2 h4 = (Tag) new H2(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tagConsumer);
        if (h4.getConsumer() != tagConsumer) {
            k530.l("Wrong exception");
            return;
        }
        h4.getConsumer().onTagStart(h4);
        h4.unaryPlus("Examples");
        h4.getConsumer().onTagEnd(h4);
        tagConsumer.finalize();
        b(tagConsumer, oj8Var.b());
    }

    public static final void b(TagConsumer tagConsumer, List list) {
        list.getClass();
        UL ul = (Tag) new UL(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tagConsumer);
        if (ul.getConsumer() != tagConsumer) {
            k530.l("Wrong exception");
            return;
        }
        ul.getConsumer().onTagStart(ul);
        UL ul2 = ul;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            FlowOrInteractiveOrPhrasingContent flowOrInteractiveOrPhrasingContent = (Tag) new LI(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), ul2.getConsumer());
            flowOrInteractiveOrPhrasingContent.getConsumer().onTagStart(flowOrInteractiveOrPhrasingContent);
            A a = (Tag) new A(ApiKt.attributesMapOf(new String[]{"href", null, "target", null, "referrerpolicy", null, Action.CLASS_ATTRIBUTE, null}), ((LI) flowOrInteractiveOrPhrasingContent).getConsumer());
            a.getConsumer().onTagStart(a);
            A a2 = a;
            a2.setHref(str);
            a2.unaryPlus(str);
            a.getConsumer().onTagEnd(a);
            flowOrInteractiveOrPhrasingContent.getConsumer().onTagEnd(flowOrInteractiveOrPhrasingContent);
        }
        ul.getConsumer().onTagEnd(ul);
        tagConsumer.finalize();
    }

    public static final void c(File file, a2g a2gVar) throws IOException {
        file.delete();
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8);
        try {
            TagConsumer tagConsumerDelayed = Delayed_consumerKt.delayed(Finalize_consumerKt.onFinalizeMap(new HTMLStreamBuilder(outputStreamWriter, true, false), new iqc((byte) 26)));
            HTML html = (Tag) new HTML(ApiKt.getEmptyMap(), tagConsumerDelayed, (String) null);
            if (html.getConsumer() != tagConsumerDelayed) {
                throw new IllegalArgumentException("Wrong exception");
            }
            html.getConsumer().onTagStart(html);
            HTML html2 = html;
            FlowOrMetaDataContent flowOrMetaDataContent = (Tag) new HEAD(ApiKt.getEmptyMap(), html2.getConsumer());
            flowOrMetaDataContent.getConsumer().onTagStart(flowOrMetaDataContent);
            FlowOrMetaDataContent flowOrMetaDataContent2 = (HEAD) flowOrMetaDataContent;
            META meta = (Tag) new META(ApiKt.attributesMapOf(new String[]{"name", null, "content", null, "charset", null}), ((FlowOrMetaDataOrPhrasingContent) flowOrMetaDataContent2).getConsumer());
            meta.getConsumer().onTagStart(meta);
            META meta2 = meta;
            meta2.setName("viewport");
            meta2.setContent("width=device-width, initial-scale=1.0");
            meta.getConsumer().onTagEnd(meta);
            META meta3 = (Tag) new META(ApiKt.attributesMapOf(new String[]{"name", null, "content", null, "charset", null}), ((FlowOrMetaDataOrPhrasingContent) flowOrMetaDataContent2).getConsumer());
            meta3.getConsumer().onTagStart(meta3);
            meta3.setCharset("UTF-8");
            meta3.getConsumer().onTagEnd(meta3);
            TITLE title = (Tag) new TITLE(ApiKt.getEmptyMap(), ((MetaDataContent) flowOrMetaDataContent2).getConsumer());
            title.getConsumer().onTagStart(title);
            title.unaryPlus("Deep Linking");
            title.getConsumer().onTagEnd(title);
            STYLE style = (Tag) new STYLE(ApiKt.attributesMapOf(LinkHeader.Parameters.Type, (String) null), flowOrMetaDataContent2.getConsumer());
            style.getConsumer().onTagStart(style);
            style.unaryPlus("body {\n    font-family: -apple-system, BlinkMacSystemFont, \"Segoe UI\", Roboto, Helvetica, Arial, sans-serif;\n    line-height: 1.6;\n    background-color: #f8f9fa;\n    color: #212529;\n    margin: 2rem auto;\n    padding: 2rem;\n    max-width: 1200px;\n  }\n  @media screen and (max-width: 767px) {\n    body {\n      margin: auto;\n      padding: 8px;\n    }\n  }\n  h1 {\n    font-size: 2.5rem;\n    color: #343a40;\n    border-bottom: 2px solid #dee2e6;\n    padding-bottom: 0.5rem;\n    margin-top: 2rem;\n  }\n  @media screen and (max-width: 767px) {\n    h1 {\n      font-size: 22px; \n    }\n  }\n  h2 {\n    font-size: 1.75rem;\n    color: #495057;\n    margin-top: 2.5rem;\n    border-bottom: 1px solid #e9ecef;\n    padding-bottom: 0.5rem;\n  }\n  @media screen and (max-width: 767px) {\n    h2 {\n      font-size: 18px; \n    }\n  }\n  table {\n    width: 100%;\n    border-collapse: collapse;\n    margin: 1.5rem 0;\n    box-shadow: 0 0 10px rgba(0, 0, 0, 0.05);\n    background-color: #fff;\n  }\n  th, td {\n    padding: 0.75rem 1rem;\n    text-align: left;\n    border: 1px solid #dee2e6;\n  }\n  th {\n    background-color: #f1f3f5;\n    font-weight: 600;\n  }\n  tr:nth-child(even) {\n    background-color: #f8f9fa;\n  }\n  code {\n    background-color: #e9ecef;\n    margin: 0;\n    font-size: 85%;\n    border-radius: 3px;\n    font-family: \"SFMono-Regular\", Consolas, \"Liberation Mono\", Menlo, Courier, monospace;\n    overflow-wrap: break-word;\n  }\n  a {\n    color: #007bff;\n    text-decoration: none;\n    word-wrap: break-word;\n  }\n  a:hover {\n    text-decoration: underline;\n  }\n  @media screen and (max-width: 767px) {\n    ul {\n      padding-left: 1.2em;\n      margin: 0;\n    }\n  }");
            style.getConsumer().onTagEnd(style);
            flowOrMetaDataContent.getConsumer().onTagEnd(flowOrMetaDataContent);
            BODY body = (Tag) new BODY(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), html2.getConsumer());
            body.getConsumer().onTagStart(body);
            a2gVar.invoke(tagConsumerDelayed);
            body.getConsumer().onTagEnd(body);
            html.getConsumer().onTagEnd(html);
            tagConsumerDelayed.finalize();
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(outputStreamWriter, th);
                throw th2;
            }
        }
    }

    public static final void d(TagConsumer tagConsumer, List list) {
        list.getClass();
        UL ul = (Tag) new UL(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tagConsumer);
        if (ul.getConsumer() != tagConsumer) {
            k530.l("Wrong exception");
            return;
        }
        ul.getConsumer().onTagStart(ul);
        UL ul2 = ul;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xi8 xi8Var = (xi8) it.next();
            FlowOrPhrasingContent flowOrPhrasingContent = (Tag) new LI(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), ul2.getConsumer());
            flowOrPhrasingContent.getConsumer().onTagStart(flowOrPhrasingContent);
            CODE code = (Tag) new CODE(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), ((LI) flowOrPhrasingContent).getConsumer());
            code.getConsumer().onTagStart(code);
            code.unaryPlus(xi8Var.a());
            code.getConsumer().onTagEnd(code);
            flowOrPhrasingContent.getConsumer().onTagEnd(flowOrPhrasingContent);
        }
        ul.getConsumer().onTagEnd(ul);
        tagConsumer.finalize();
    }

    public static final void e(TagConsumer tagConsumer, Map map) {
        map.getClass();
        TABLE table = (Tag) new TABLE(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tagConsumer);
        if (table.getConsumer() != tagConsumer) {
            k530.l("Wrong exception");
            return;
        }
        table.getConsumer().onTagStart(table);
        TABLE table2 = table;
        TR tr = (Tag) new TR(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), table2.getConsumer());
        tr.getConsumer().onTagStart(tr);
        TR tr2 = tr;
        TH th = (Tag) new TH(ApiKt.attributesMapOf(new String[]{Action.SCOPE_ATTRIBUTE, null, Action.CLASS_ATTRIBUTE, null}), tr2.getConsumer());
        th.getConsumer().onTagStart(th);
        th.unaryPlus("Key");
        th.getConsumer().onTagEnd(th);
        TH th2 = (Tag) new TH(ApiKt.attributesMapOf(new String[]{Action.SCOPE_ATTRIBUTE, null, Action.CLASS_ATTRIBUTE, null}), tr2.getConsumer());
        th2.getConsumer().onTagStart(th2);
        th2.unaryPlus("Description");
        th2.getConsumer().onTagEnd(th2);
        TH th3 = (Tag) new TH(ApiKt.attributesMapOf(new String[]{Action.SCOPE_ATTRIBUTE, null, Action.CLASS_ATTRIBUTE, null}), tr2.getConsumer());
        th3.getConsumer().onTagStart(th3);
        th3.unaryPlus("Value");
        th3.getConsumer().onTagEnd(th3);
        tr.getConsumer().onTagEnd(tr);
        for (Map.Entry entry : map.entrySet()) {
            TR tr3 = (Tag) new TR(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), table2.getConsumer());
            tr3.getConsumer().onTagStart(tr3);
            TR tr4 = tr3;
            TD td = (Tag) new TD(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tr4.getConsumer());
            td.getConsumer().onTagStart(td);
            td.unaryPlus((String) entry.getKey());
            td.getConsumer().onTagEnd(td);
            TD td2 = (Tag) new TD(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tr4.getConsumer());
            td2.getConsumer().onTagStart(td2);
            td2.unaryPlus(((ri8) entry.getValue()).b);
            td2.getConsumer().onTagEnd(td2);
            TD td3 = (Tag) new TD(ApiKt.attributesMapOf(Action.CLASS_ATTRIBUTE, (String) null), tr4.getConsumer());
            td3.getConsumer().onTagStart(td3);
            td3.unaryPlus(((ri8) entry.getValue()).a.a());
            td3.getConsumer().onTagEnd(td3);
            tr3.getConsumer().onTagEnd(tr3);
        }
        table.getConsumer().onTagEnd(table);
        tagConsumer.finalize();
    }
}
