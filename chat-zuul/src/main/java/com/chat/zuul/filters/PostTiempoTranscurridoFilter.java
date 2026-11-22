package com.chat.zuul.filters;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.netflix.zuul.ZuulFilter;
import com.netflix.zuul.context.RequestContext;
import com.netflix.zuul.exception.ZuulException;

@Component
public class PostTiempoTranscurridoFilter extends ZuulFilter {

    private static final Logger Log =
            LoggerFactory.getLogger(PostTiempoTranscurridoFilter.class);

    @Override
    public boolean shouldFilter() {
        return true;
    }

    @Override
    public Object run() throws ZuulException {

        RequestContext ctx = RequestContext.getCurrentContext();
        HttpServletRequest request = ctx.getRequest();

        Long tiempoInicio = (Long) ctx.get("tiempoInicio");

        if (tiempoInicio != null) {

            long tiempoFinal = System.currentTimeMillis();

            long tiempoTranscurrido =
                    tiempoFinal - tiempoInicio;

            Log.info("Entrando a Post Filter");
            Log.info("Peticion: {} {}", request.getMethod(),
                    request.getRequestURI());

            Log.info("Tiempo transcurrido: {} ms",
                    tiempoTranscurrido);

            ctx.getResponse().setHeader(
                    "X-Tiempo-Transcurrido",
                    tiempoTranscurrido + " ms");
        }

        return null;
    }

    @Override
    public String filterType() {
        return "post";
    }

    @Override
    public int filterOrder() {
        return 1;
    }
}
