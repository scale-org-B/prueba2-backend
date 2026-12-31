package com.tss.tssmanager_backend.security;

import com.tss.tssmanager_backend.entity.ConfiguracionEmpresa;
import com.tss.tssmanager_backend.repository.ConfiguracionEmpresaRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ModuloInterceptor implements HandlerInterceptor {

    @Autowired
    private ConfiguracionEmpresaRepository configuracionEmpresaRepository;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;

            ModuloRequerido moduloRequerido = handlerMethod.getMethodAnnotation(ModuloRequerido.class);
            if (moduloRequerido == null) {
                moduloRequerido = handlerMethod.getBeanType().getAnnotation(ModuloRequerido.class);
            }

            if (moduloRequerido != null) {
                ConfiguracionEmpresa config = configuracionEmpresaRepository.findById(1).orElse(new ConfiguracionEmpresa());
                boolean accesoPermitido = true;

                switch (moduloRequerido.value()) {
                    case CONFIGURACION: accesoPermitido = config.getModuloConfiguracionActivo() != null ? config.getModuloConfiguracionActivo() : true; break;
                    case EMPRESAS: accesoPermitido = config.getModuloEmpresasActivo() != null ? config.getModuloEmpresasActivo() : true; break;
                    case TRATOS: accesoPermitido = config.getModuloTratosActivo() != null ? config.getModuloTratosActivo() : true; break;
                    case REPORTES: accesoPermitido = config.getModuloReportesActivo() != null ? config.getModuloReportesActivo() : true; break;
                    case METRICAS: accesoPermitido = config.getModuloMetricasActivo() != null ? config.getModuloMetricasActivo() : true; break;
                    case BALANCE: accesoPermitido = config.getModuloBalanceActivo() != null ? config.getModuloBalanceActivo() : true; break;
                    case TRANSACCIONES: accesoPermitido = config.getModuloTransaccionesActivo() != null ? config.getModuloTransaccionesActivo() : true; break;
                    case COTIZACIONES: accesoPermitido = config.getModuloCotizacionesActivo() != null ? config.getModuloCotizacionesActivo() : true; break;
                    case FACTURACION: accesoPermitido = config.getModuloFacturacionActivo() != null ? config.getModuloFacturacionActivo() : true; break;
                    case CUENTAS_COBRAR: accesoPermitido = config.getModuloCxcActivo() != null ? config.getModuloCxcActivo() : true; break;
                    case CUENTAS_PAGAR: accesoPermitido = config.getModuloCxpActivo() != null ? config.getModuloCxpActivo() : true; break;
                    case COMISIONES: accesoPermitido = config.getModuloComisionesActivo() != null ? config.getModuloComisionesActivo() : true; break;
                    case CALENDARIO: accesoPermitido = config.getModuloCalendarioActivo() != null ? config.getModuloCalendarioActivo() : true; break;
                }

                if (!accesoPermitido) {
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Acceso denegado. El modulo se encuentra desactivado.\"}");
                    return false;
                }
            }
        }
        return true;
    }
}