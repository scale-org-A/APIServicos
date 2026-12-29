package br.com.plgs.AppServices.scheduler;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import br.com.plgs.AppServices.enums.PaymentStatus;
import br.com.plgs.AppServices.model.Services;
import br.com.plgs.AppServices.repository.ServicesRepository;

@Component
public class PaymentStatusScheduler {

    @Autowired
    private ServicesRepository servicesRepository;


	@Scheduled(cron = "0 0 10 * * ?") // Todos os dias 10:00
	public void updatePaymentStatus() {

		List<Services> services = servicesRepository.findPendingServices();

		for (Services service : services) {
			if (service.getDueDate().isBefore(LocalDate.now())
					&& service.getPaymentStatus() == PaymentStatus.Pendente) {
				service.setPaymentStatus(PaymentStatus.Vencido);
				servicesRepository.save(service);
			}
		}
	}
}