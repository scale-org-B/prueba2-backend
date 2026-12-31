package com.tss.tssmanager_backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "\"Configuracion_Empresa\"")
@Data
public class ConfiguracionEmpresa {
    @Id
    private Integer id;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "eslogan")
    private String eslogan;

    @Column(name = "correo_contacto")
    private String correoContacto;

    @Column(name = "telefono_movil")
    private String telefonoMovil;

    @Column(name = "telefono_fijo")
    private String telefonoFijo;

    @Column(name = "direccion_principal")
    private String direccionPrincipal;

    @Column(name = "modulo_crm_activo")
    private Boolean moduloCrmActivo = true;

    @Column(name = "modulo_admin_activo")
    private Boolean moduloAdminActivo = true;

    @Column(name = "modulo_configuracion_activo")
    private Boolean moduloConfiguracionActivo = true;

    @Column(name = "modulo_empresas_activo")
    private Boolean moduloEmpresasActivo = true;

    @Column(name = "modulo_tratos_activo")
    private Boolean moduloTratosActivo = true;

    @Column(name = "modulo_reportes_activo")
    private Boolean moduloReportesActivo = true;

    @Column(name = "modulo_metricas_activo")
    private Boolean moduloMetricasActivo = true;

    @Column(name = "modulo_balance_activo")
    private Boolean moduloBalanceActivo = true;

    @Column(name = "modulo_transacciones_activo")
    private Boolean moduloTransaccionesActivo = true;

    @Column(name = "modulo_cotizaciones_activo")
    private Boolean moduloCotizacionesActivo = true;

    @Column(name = "modulo_facturacion_activo")
    private Boolean moduloFacturacionActivo = true;

    @Column(name = "modulo_cxc_activo")
    private Boolean moduloCxcActivo = true;

    @Column(name = "modulo_cxp_activo")
    private Boolean moduloCxpActivo = true;

    @Column(name = "modulo_comisiones_activo")
    private Boolean moduloComisionesActivo = true;

    @Column(name = "modulo_calendario_activo")
    private Boolean moduloCalendarioActivo = true;

    @Version
    private Long version;

    @CreationTimestamp
    @Column(name = "fecha_creacion")
    private LocalDateTime fechacreacion;

    @UpdateTimestamp
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechamodificacion;
}