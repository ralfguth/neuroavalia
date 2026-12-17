package br.com.neuroavalia.shared.core.domain.valueobject;

/**
 * Referências bibliográficas citadas pelos instrumentos e pelo motor de pré-diagnóstico.
 * Toda regra de interpretação aponta para uma delas.
 */
public enum Referencia {

	KESSLER_2005("Kessler, R. C. et al. (2005). The World Health Organization Adult ADHD Self-Report Scale (ASRS): a short screening scale for use in the general population. Psychological Medicine, 35(2), 245-256."),

	MATTOS_2006("Mattos, P. et al. (2006). Adaptação transcultural para o português da escala Adult Self-Report Scale para avaliação do transtorno de déficit de atenção/hiperatividade (TDAH) em adultos. Revista de Psiquiatria Clínica, 33(4), 188-194."),

	BARON_COHEN_2001("Baron-Cohen, S., Wheelwright, S., Skinner, R., Martin, J. & Clubley, E. (2001). The Autism-Spectrum Quotient (AQ): evidence from Asperger syndrome/high-functioning autism, males and females, scientists and mathematicians. Journal of Autism and Developmental Disorders, 31(1), 5-17."),

	WOODBURY_SMITH_2005("Woodbury-Smith, M. R., Robinson, J., Wheelwright, S. & Baron-Cohen, S. (2005). Screening adults for Asperger syndrome using the AQ: a preliminary study of its diagnostic validity in clinical practice. Journal of Autism and Developmental Disorders, 35(3), 331-335."),

	DSM_5("American Psychiatric Association (2022). Diagnostic and Statistical Manual of Mental Disorders, Fifth Edition, Text Revision (DSM-5-TR). Washington, DC: American Psychiatric Association Publishing."),

	WECHSLER_2008("Wechsler, D. (2008). Wechsler Adult Intelligence Scale, Fourth Edition (WAIS-IV). San Antonio, TX: Pearson. Edição brasileira: Wechsler, D. (2004). WAIS-III, adaptação e padronização de E. Nascimento. São Paulo: Casa do Psicólogo."),

	RIMM_2008("Rimm, S., Gilman, B. & Silverman, L. (2008). Nontraditional applications of traditional testing. In: VanTassel-Baska, J. (Ed.), Alternative Assessments With Gifted and Talented Students (cap. 11). Waco, TX: Prufrock Press."),

	WEBB_2016("Webb, J. T., Amend, E. R., Beljan, P., Webb, N. E., Kuzujanakis, M., Olenchak, F. R. & Goerss, J. (2016). Misdiagnosis and Dual Diagnoses of Gifted Children and Adults: ADHD, Bipolar, OCD, Asperger's, Depression, and Other Disorders (2nd ed.). Tucson, AZ: Great Potential Press."),

	LAI_2019("Lai, M.-C. et al. (2019). Prevalence of co-occurring mental health diagnoses in the autism population: a systematic review and meta-analysis. The Lancet Psychiatry, 6(10), 819-829."),

	REIS_2014("Reis, S. M., Baum, S. M. & Burke, E. (2014). An operational definition of twice-exceptional learners: implications and applications. Gifted Child Quarterly, 58(3), 217-230."),

	THEILING_2016("Theiling, J. & Petermann, F. (2016). Neuropsychological profiles on the WAIS-IV of adults with ADHD. Journal of Attention Disorders, 20(11), 913-924."),

	HULL_2017("Hull, L. et al. (2017). \"Putting on my best normal\": social camouflaging in adults with autism spectrum conditions. Journal of Autism and Developmental Disorders, 47(8), 2519-2534.");

	private final String citacao;

	Referencia(String citacao) {
		this.citacao = citacao;
	}

	public String citacao() {
		return citacao;
	}
}
