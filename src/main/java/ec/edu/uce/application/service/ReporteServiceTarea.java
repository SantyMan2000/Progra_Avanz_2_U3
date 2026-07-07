package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
@Dependent
public class ReporteServiceTarea implements Runnable{

//@Inject
ReporteService reporteService;

private Reporte reporte;



public void setReporteService(ReporteService reporteService) {
    this.reporteService = reporteService;
}



public void setReporte(Reporte reporte) {
    this.reporte = reporte;
}



@Override
public void run(){
    System.out.println(this.reporteService);
    this.reporteService.guardar(this.reporte);
}
}
